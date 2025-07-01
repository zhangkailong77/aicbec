<!--
 * @Author: lijiangdong
 * @Date: 2024-02-21 16:24:14
 * @LastEditTime: 2024-04-15 11:52:13
 * @LastEditors: zuoben 1214237256@qq.com
 * @FilePath: \srwasu-cbec-web\src\views\judges\video\score.vue
 * @Description: 直播作品评分
-->

<template>
  <div class="page">
    <el-breadcrumb :separator-icon="ArrowRight">
      <el-breadcrumb-item :to="{ path: '/judges/index' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/judges/practice' }"
        >直播作品列表</el-breadcrumb-item
      >
      <el-breadcrumb-item>直播作品详情</el-breadcrumb-item>
    </el-breadcrumb>

    <div class="page-item title-time">
      <div class="title-left flex items-center">
        <img width="32" height="32" src="@/assets/imgs/contestant/w_icon.png" />
        <div class="pl-10px">
          <div>{{ works.teamId }} {{ works.teamName }}</div>
          <div class="title-small">{{ works.name }}</div>
        </div>
      </div>
      <div class="title-right flex items-center">
        <div class="title-right-f">
          <div class="title-right-text">总得分</div>
          <div class="title-right-num">{{ grade }}</div>
        </div>
        <div class="title-right-b">
          <span class="right-btn-re" @click="returnPage">返回</span>
          <span class="right-btn-sub" @click="submitScore">提交分数</span>
        </div>
      </div>
    </div>

    <div class="body">
      <el-row :gutter="20">
        <el-col :span="16" v-if="!productList || productList.length === 0">
          <div class="page-item works">
            <div class="video-body">
              <video
                class="works-video"
                :src="worksUrl"
                width="100%"
                height="100%"
                controls
                @contextmenu.prevent="true"
                controlsList="nodownload"
              ></video>
            </div>
          </div>
        </el-col>
        <el-col :span="8" v-if="productList && productList.length > 0">
          <div class="page-item works">
            <div class="video-body">
              <video
                class="works-video"
                :src="worksUrl"
                width="100%"
                height="100%"
                controls
                @contextmenu.prevent="true"
                controlsList="nodownload"
              >
                <!-- <source :src="worksUrl" type="video/mp4" /> -->
              </video>
            </div>
          </div>
        </el-col>
        <el-col :span="8" v-if="productList && productList.length > 0">
          <div class="page-item works scroll">
            <!-- 循环productList -->
            <div class="product-item" v-for="(item, index) in productList" :key="index">
              <div class="mt-10px">
                <p class="p-small">产品{{ index + 1 }}</p>
              </div>
              <div class="mt-10px flex">
                <div class="img-carousel">
                  <el-carousel
                    width="200px"
                    height="200px"
                    indicator-position="none"
                    v-if="item.productImages && item.productImages.length > 0"
                  >
                    <el-carousel-item
                      v-for="(img, index) in item.productImages"
                      :key="img"
                    >
                      <el-image
                        style="width: 200px; height: 200px"
                        preview-teleported
                        :src="img"
                        :zoom-rate="1.2"
                        :max-scale="7"
                        :min-scale="0.2"
                        :preview-src-list="item.productImages"
                        :initial-index="index"
                        fit="cover"
                      />
                    </el-carousel-item>
                  </el-carousel>
                </div>
                <div class="pl-20px">
                  <p class="p-name">{{ item.productName }}</p>
                  <p class="p-small">分类: {{ item.productCategory }}</p>
                  <p class="p-small">品牌: {{ item.brand }}</p>
                  <p class="p-price" v-if="item.minPrice && item.maxPrice">
                    ${{ item.minPrice }}-{{ item.maxPrice }}
                  </p>
                </div>
              </div>
              <div
                v-if="item.specificationJson && item.specificationJson.length"
                class="mt-20px"
              >
                <el-table :data="item.specificationJson[1]" border style="width: 100%">
                  <el-table-column
                    v-for="(domain, index) in item.specificationJson[0]"
                    :key="index"
                    :prop="domain.key + 'opt'"
                    :label="domain.value.variationName"
                  />
                  <el-table-column label="Retail price" prop="retailPrice" />
                  <el-table-column label="Quantity" prop="quantity" />
                  <el-table-column label="Seller SKU" prop="sellerSKU" />
                </el-table>
              </div>
              <div class="description">
                <p class="p-small">产品详情</p>
                <div v-html="item.description"></div>
              </div>
            </div>
          </div>
        </el-col>
        <el-col :span="8" v-if="['215', '216', '217'].includes(juryId)">
          <div class="page-item">
            <div class="form-item" v-for="(item, index) in gradeInput" :key="index">
              <div class="flex items-center">
                <img
                  width="18"
                  height="18"
                  src="@/assets/imgs/contestant/point_icon.png"
                />
                <div style="padding-left: 4px">{{ item.name }}</div>
              </div>
              <!-- <div class="form-item-tips mt-10px">这里进行评分要求说明这里进行评分要求说明这里进行评分要求说明这里进行评分要求说明这里进行评分要求说明这里进行评分要求说明</div> -->
              <div class="form-item-tips mt-10px">{{ item.text }}</div>
              <el-input
                class="mt-8px"
                @input="onChange(item, index)"
                v-model="item.tips"
                placeholder="请输入内容"
                type="textarea"
              />
            </div>
            <div>
              <div class="flex items-center">
                <img
                  width="18"
                  height="18"
                  src="@/assets/imgs/contestant/point_icon.png"
                />
                <div style="padding-left: 4px">评语</div>
              </div>

              <el-input
                class="mt-8px"
                v-model="comments"
                placeholder="请输入内容,不少于50字"
                type="textarea"
                maxlength="200"
                show-word-limit
              />
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ArrowRight } from "@element-plus/icons-vue";
import { update as updateWorks, get as getWorks } from "@/api/race/worksGrade/index";
import * as TikTokApi from "@/api/tiktok/product";
import { ElMessage } from "element-plus";
import { useRouter } from "vue-router";
const router = useRouter();

const productList = ref([
  // {
  //   "id": 32,
  //   "productName": "商品测试1商品测试1商品测试1商品测试1商品测试1商品测试1商品测试1商品测试1商品测试1商品测试1商品测试1商品测试1商品测试1商品测试1商品测试1",
  //   "productCategory": "Home Supplies",
  //   "brand": "暂无品牌",
  //   "productImages": ['https://yanzhilifang.oss-cn-beijing.aliyuncs.com/dc945638387e0f39c9814ffce2c58b72d4a3cf004a159b78fb0dcc7b58b8467a.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/b8f09ab34a4de72eaf30a31cfe4ab1e13a7a03a71fbcad5d6daae216cd324a98.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/8f50e2759e377f274d639980927b0f7151a0e3dae17f8a339520408029eeac7b.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/625aab50a023cc511b690c3faff67e1951ed17d14eca87ddc7ca6fc6d94978f3.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/e44c54409356b39c40d58812006a7a8569299b81936b5b18ae5e0860743d5c3e.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/4ca3181a19265ca9be158c7fc72a266231c70167c2833ef38df0b65821a120eb.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/eae475bb6eea84515c09ec039b13023e79a8ed4a717c6bfa42e5a3f02d279e09.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/c85a81d4438acdb539848187292e264922ebf4b9ce355adc9d402891cd2d2c01.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/36fab64629c9994313dba18cbe10fb8926113720356174e9d4ced7fbafbe54b5.png'],
  //   "description": "<p>3333333333333333333333333333333描述描述33</p>",
  //   "specificationJson": [[{ "key": 1710401526006, "value": { "options": [{ "key": 1710401526006, "value": "红" }, { "key": 1710401540053, "value": "黑" }], "variationName": "颜色" } }], [{ "retailPrice": "100", "quantity": "2", "sellerSKU": "2131242", "1710401526006opt": "红" }, { "retailPrice": "200", "quantity": "3", "sellerSKU": "4214214", "1710401526006opt": "黑" }]],
  //   "createName": "测试视频评分11",
  //   minPrice: 100,
  //   maxPrice: 200
  // },
  // {
  //   "id": 33,
  //   "productName": "测试商品222测试商品222测试商品222测试商品222",
  //   "productCategory": "Home Supplies",
  //   "brand": "暂无品牌123",
  //   "productImages": ['https://yanzhilifang.oss-cn-beijing.aliyuncs.com/dc945638387e0f39c9814ffce2c58b72d4a3cf004a159b78fb0dcc7b58b8467a.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/b8f09ab34a4de72eaf30a31cfe4ab1e13a7a03a71fbcad5d6daae216cd324a98.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/8f50e2759e377f274d639980927b0f7151a0e3dae17f8a339520408029eeac7b.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/625aab50a023cc511b690c3faff67e1951ed17d14eca87ddc7ca6fc6d94978f3.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/e44c54409356b39c40d58812006a7a8569299b81936b5b18ae5e0860743d5c3e.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/4ca3181a19265ca9be158c7fc72a266231c70167c2833ef38df0b65821a120eb.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/eae475bb6eea84515c09ec039b13023e79a8ed4a717c6bfa42e5a3f02d279e09.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/c85a81d4438acdb539848187292e264922ebf4b9ce355adc9d402891cd2d2c01.png', 'https://yanzhilifang.oss-cn-beijing.aliyuncs.com/36fab64629c9994313dba18cbe10fb8926113720356174e9d4ced7fbafbe54b5.png'],
  //   "description": "<p>3333333333333333333333333333333描述描述33</p>",
  //   "specificationJson": [[{ "key": 1710401526006, "value": { "options": [{ "key": 1710401526006, "value": "红" }, { "key": 1710401540053, "value": "黑" }], "variationName": "颜色" } }], [{ "retailPrice": "100", "quantity": "2", "sellerSKU": "2131242", "1710401526006opt": "红" }, { "retailPrice": "200", "quantity": "3", "sellerSKU": "4214214", "1710401526006opt": "黑" }]],
  //   "createName": "测试视频评分11",
  //   minPrice: 100,
  //   maxPrice: 200
  // }
]);
const comments = ref();
const grade = ref(0);
const gradeInput = ref([
  {
    name: "脚本撰写与执行（30分）",
    text:
      "内容创意（12分）：直播内容是否展现出独特性和新颖性，是否能够吸引观众的注意。主题明确性（10分）：直播的主题是否清晰，是否与产品或品牌紧密相关。吸引力（8分）：直播是否具有吸引并保持观众兴趣的元素，比如故事性、情感连接等。",
    num: 30,
    tips: "",
  },
  {
    name: "产品展示与解说能力（30分）",
    text:
      "产品熟悉程度（20分）：选手对产品的了解程度，是否能够准确、详尽地介绍产品特点和优势。表达能力（10分）：信息是否传达清晰，语言表达是否流畅自然。",
    num: 30,
    tips: "",
  },
  {
    name: "直播表现力（10分）",
    text:
      "视频质量（5分）：直播的视听质量，包括画面、声音清晰度及稳定性。表现力（5分）：选手的镜头感、语言魅力和情感表达能力。",
    num: 10,
    tips: "",
  },
  {
    name: "直播间背景装扮（20分）",
    text: "直播间背景的美观性、主题相关性、创意性和专业性。",
    num: 20,
    tips: "",
  },
  {
    name: "表达能力（10分）",
    text: "信息是否传达清晰，语言表达是否流畅自然。",
    num: 10,
    tips: "",
  },
]);

const worksUrl = ref("");
const works = ref({
  teamId: "",
  teamName: "",
  name: "",
  url: "",
  grade: 0,
  gradePoint: "",
  workId: "",
});
const juryId = ref("");
const getWorksDetail = async () => {
  const id = router.currentRoute.value.query.id;
  console.log(router.currentRoute);
  const res = await getWorks({ id: Number(id) });
  console.log(res);
  if (!res) return;
  juryId.value = String(res.juryId);
  console.log(juryId.value);
  worksUrl.value = res.url;
  comments.value = res.comments;
  console.log("worksUrl:", worksUrl);
  grade.value = res.grade;
  if (res && res.gradePoint) {
    gradeInput.value.forEach((item, index) => {
      item.tips = res.gradePoint.split(",")[index];
    });
  }

  works.value = res;
};

const submitScore = async () => {
  let flag = true;
  console.log(comments.value);
  gradeInput.value.forEach((item) => {
    if (item.tips === "") {
      flag = false;
    }
  });

  if (
    !comments.value ||
    typeof comments.value !== "string" ||
    comments.value.trim() === ""
  ) {
    ElMessage.error("请填写评语");
    return;
  }

  // 检查字数是否大于 50
  if (comments.value.trim().length < 50) {
    ElMessage.error("评语内容需至少包含 50 个字");
    return;
  }
  if (flag) {
    let gradePoint = "";
    gradeInput.value.forEach((item, index) => {
      gradePoint += `${item.tips}`;
      if (index !== gradeInput.value.length - 1) {
        gradePoint += ",";
      }
    });

    await updateWorks({
      id: Number(router.currentRoute.value.query.id),
      grade: grade.value,
      gradePoint: gradePoint,
      teamId: Number(works.value.teamId),
      workId: Number(works.value.workId),
      comments: comments.value,
    });
    returnPage();
  } else {
    ElMessage.error("请填写完整分数");
  }
};

const returnPage = () => {
  router.go(-1);
};

const onChange = (item: any, index: number) => {
  let val = item.tips;
  if (val === "") {
    grade.value = 0;
  } else {
    const reg = /^[0-9]+(.[0-9]{0,1})?$/;
    console.log(parseFloat(val) )
    if (reg.test(val) && parseFloat(val) <= item.num && parseFloat(val) > 0) {
      sumGrade();
    } else {
      // 如果值大于20,设置为20
      if (parseFloat(val) > item.num) {
        gradeInput.value[index].tips = item.num;
        sumGrade();
      } else {
        gradeInput.value[index].tips = "";
        sumGrade();
      }
      ElMessage.error(`请输入0-${item.num}的分数`);
    }
  }
};

const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  workGid: router.currentRoute.value.query.id,
});
const getPageProduct = async () => {
  const data = await TikTokApi.getProductPageByWorkId(queryParams);
  data.list.forEach((item: any) => {
    if (item.productImages) {
      item.productImages = item.productImages.split(",");
      item.productImages = item.productImages.filter((item: string) => item !== "");
    }

    if (item.specificationJson) {
      item.specificationJson = JSON.parse(item.specificationJson);
      if (item.specificationJson[1] && item.specificationJson[1].length > 0) {
        item.specificationJson[1].forEach((item2: any, index: number) => {
          if (index == 0) {
            item.minPrice = item2.retailPrice;
          }
          if (index == item.specificationJson[1].length - 1) {
            item.maxPrice = item2.retailPrice;
          }
        });
      }
    }
  });
  productList.value = data.list;
  console.log("productList:", productList);
};

function sumGrade() {
  let sum = 0;
  gradeInput.value.forEach((item) => {
    if (item.tips !== "") {
      sum += parseFloat(item.tips);
    }
  });
  grade.value = sum;
}

onMounted(() => {
  getWorksDetail();
  getPageProduct();
});
</script>

<style lang="scss" scoped>
.page {
  position: relative;
  width: 100%;
  height: 100%;
  min-width: 1200px;
  padding: 20px;
  background-color: #f4f5f7;
  box-sizing: border-box;
}

.page-item {
  padding: 20px;
  margin-top: 20px;
  overflow: hidden;
  background-color: #fff;
  border-radius: 12px;

  .video-body {
    display: flex;
    width: 100%;
    height: 100%;
    align-items: center;
    justify-content: center;
  }
}

.title-time {
  display: flex;
  height: 88px;
  padding: 0 20px;
  margin-top: 20px;
  align-items: center;
  justify-content: space-between;

  .title-left {
    font-size: 18px;
    font-weight: 600;
    color: #3d3d3d;
  }

  .title-small {
    font-size: 16px;
    font-weight: 400;
    color: #666;
  }

  .title-right {
    .title-right-f {
      padding-right: 30px;
      text-align: center;
      border-right: 1px solid #d8d8d8;

      .title-right-text {
        font-size: 14px;
        font-weight: 400;
      }

      .title-right-num {
        font-size: 28px;
        font-weight: 400;
        color: #e94e45;
      }
    }

    .title-right-b {
      padding-left: 30px;

      .right-btn-re {
        display: inline-block;
        width: 88px;
        height: 36px;
        margin-right: 15px;
        font-size: 14px;
        font-weight: 400;
        line-height: 36px;
        color: #2742ac;
        text-align: center;
        cursor: pointer;
        border: 1px solid #2742ac;
        border-radius: 4px;
        box-sizing: border-box;
      }

      .right-btn-sub {
        display: inline-block;
        width: 88px;
        height: 36px;
        font-size: 14px;
        font-weight: 400;
        line-height: 36px;
        color: #fff;
        text-align: center;
        cursor: pointer;
        background: #2742ac;
        border-radius: 4px;
      }
    }
  }
}

.body {
  .works {
    height: 780px;
    padding: 35px 20px;
  }

  .img-carousel {
    width: 200px;
    height: 200px;
    flex-shrink: 0;
  }

  .product-item + .product-item {
    margin-top: 20px;
    border-top: 1px solid #ebeef5;
  }

  .p-name {
    margin-top: 0;
    font-size: 18px;
    font-weight: 600;
  }

  .p-small {
    margin: 3px 0;
    font-weight: 600;
  }

  .p-price {
    margin-top: 20px;
    margin-bottom: 0;
    font-size: 24px;
    font-weight: bolder;
  }

  .description {
    img {
      max-width: 80%;
    }
  }

  .form-item {
    & + .form-item {
      margin-top: 20px;
    }

    .form-item-tips {
      font-size: 14px;
      font-weight: 400;
      color: #666;
    }
  }
}

.flex {
  display: flex;
  align-items: center;
}

.scroll {
  overflow-y: auto;
}
</style>
