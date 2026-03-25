/*
 * @Author: maxing m1785110838@163.com
 * @Date: 2024-05-09 16:31:30
 * @LastEditors: maxing m1785110838@163.com
 * @LastEditTime: 2024-05-09 16:36:15
 * @FilePath: download.ts
 * @Descripttion: 
 */
const download0 = (data: Blob, fileName: string, mineType: string) => {
  // 创建 blob
  const blob = new Blob([data], { type: mineType })
  // 创建 href 超链接，点击进行下载
  window.URL = window.URL || window.webkitURL
  const href = URL.createObjectURL(blob)
  const downA = document.createElement('a')
  downA.href = href
  downA.download = fileName
  downA.click()
  // 销毁超连接
  window.URL.revokeObjectURL(href)
}

const download = {
  // 下载 Excel 方法
  excel: (data: Blob, fileName: string) => {
    download0(data, fileName, 'application/vnd.ms-excel')
  },
  csv:(data: Blob, fileName: string) => {
    download0(data, fileName, 'text/csv')
  }
}
export default  download