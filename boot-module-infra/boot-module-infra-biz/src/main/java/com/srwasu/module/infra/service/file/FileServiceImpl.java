package com.srwasu.module.infra.service.file;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.io.FileUtils;
import com.srwasu.framework.common.util.ip.IPUtils;
import com.srwasu.framework.file.core.client.FileClient;
import com.srwasu.framework.file.core.utils.FileTypeUtils;
import com.srwasu.module.infra.api.file.dto.FileRespDTO;
import com.srwasu.module.infra.controller.admin.file.vo.file.FilePageReqVO;
import com.srwasu.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.srwasu.module.infra.dal.dataobject.file.FileDO;
import com.srwasu.module.infra.dal.mysql.file.FileMapper;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.infra.enums.ErrorCodeConstants.FILE_NOT_EXISTS;

/**
 * 文件 Service 实现类
 *
 * @author BOOT源码
 */
@Service
public class FileServiceImpl implements FileService {

    @Resource
    private FileConfigService fileConfigService;

    @Resource
    private FileMapper fileMapper;

    @Override
    public PageResult<FileDO> getFilePage(FilePageReqVO pageReqVO) {
        return fileMapper.selectPage(pageReqVO);
    }

    @Value("${spring.profiles.active:local}")
    private String active;

    @Override
    @SneakyThrows
    public String createFile(String name, String path, byte[] content) {
        // 计算默认的 path 名
        String type = FileTypeUtils.getMineType(content, name);
        if (StrUtil.isEmpty(path)) {
            path = FileUtils.generatePath(content, name);
        }
        // 如果 name 为空，则使用 path 填充
        if (StrUtil.isEmpty(name)) {
            name = path;
        }
        // 上传到文件存储器
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "客户端(master) 不能为空");
        String url = client.upload(content, path, type);
        // 如果是本地测试环境则替换127.0.0.1 为本地局域网地址
        if (active.equals("local")) {
            url = url.replace("http://127.0.0.1:48080", String.format("http://%s:48080", IPUtils.getLocalIP()));
        }
        // 保存到数据库
        FileDO file = new FileDO();
        file.setConfigId(client.getId());
        file.setName(name);
        file.setPath(path);
        file.setUrl(url);
        file.setType(type);
        file.setSize(content.length);
        fileMapper.insert(file);
        return url;
    }

    @Override
    public void deleteFile(Long id) throws Exception {
        // 校验存在
        FileDO file = validateFileExists(id);

        // 从文件存储器中删除
        FileClient client = fileConfigService.getFileClient(file.getConfigId());
        Assert.notNull(client, "客户端({}) 不能为空", file.getConfigId());
        client.delete(file.getPath());

        // 删除记录
        fileMapper.deleteById(id);
    }

    private FileDO validateFileExists(Long id) {
        FileDO fileDO = fileMapper.selectById(id);
        if (fileDO == null) {
            throw exception(FILE_NOT_EXISTS);
        }
        return fileDO;
    }

    @Override
    public byte[] getFileContent(Long configId, String path) throws Exception {
        FileClient client = fileConfigService.getFileClient(configId);
        Assert.notNull(client, "客户端({}) 不能为空", configId);
        return client.getContent(path);
    }

    @Override
    public FileRespVO createRFile(String name, String path, byte[] content) throws Exception {
        // 计算默认的 path 名
        String type = FileTypeUtils.getMineType(content, name);
        if (StrUtil.isEmpty(path)) {
            path = FileUtils.generatePath(content, name);
        }
        // 如果 name 为空，则使用 path 填充
        if (StrUtil.isEmpty(name)) {
            name = path;
        }
        // 上传到文件存储器
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "客户端(master) 不能为空");
        String url = client.upload(content, path, type);
        // 如果是本地测试环境则替换127.0.0.1 为本地局域网地址
        if (active.equals("local")) {
            url = url.replace("http://127.0.0.1:48080", String.format("http://%s:48080", IPUtils.getLocalIP()));
        }
        // 保存到数据库
        FileDO file = new FileDO();
        file.setConfigId(client.getId());
        file.setName(name);
        file.setPath(path);
        file.setUrl(url);
        file.setType(type);
        file.setSize(content.length);
        fileMapper.insert(file);
        return BeanUtil.toBean(file,FileRespVO.class);
    }

    @Override
    public FileRespDTO getFileById(Long fileId) {
        validateFileExists(fileId);
        FileDO fileDO = fileMapper.selectById(fileId);
        FileRespDTO fileRespDTO = BeanUtil.copyProperties(fileDO, FileRespDTO.class);
        return fileRespDTO;
    }

}
