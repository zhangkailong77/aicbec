<!--
 * @Description: 
 * @Author: zuoben
 * @Date: 2024-01-10 11:00:47
 * @LastEditTime: 2024-05-09 18:29:13
 * @LastEditors: maxing m1785110838@163.com
 * @Reference: 
-->

<template>
  <div>
    <el-page-header @back="goBack" title="Manage Products" />

    <el-row class="label" :gutter="20">
      <el-col :span="16">
        <div class="product-title">
          <span>Manage Product</span>
        </div>
      </el-col>
      <el-col :span="8">
        <el-button @click="submitForm(ruleFormRef, 0)">Save as a draft</el-button>
        <el-button @click="submitForm(ruleFormRef, 1)">Submit for review</el-button>
      </el-col>
    </el-row>

    <el-row :gutter="80">
      <el-col :span="5">
        <div class="menu-div">
          <div class="product-title">
            <div>Suggestions</div>
            <div>
              Complete product information can helpincrease your product exposure.
            </div>
          </div>
          <el-menu :default-active="activeIndex" @select="handleSelect">
            <el-menu-item index="1">
              <span>Basic information</span>
            </el-menu-item>
            <el-menu-item index="2">
              <span>Media</span>
            </el-menu-item>
            <el-menu-item index="3">
              <span>Product Details</span>
            </el-menu-item>
            <el-menu-item index="4">
              <span>Sales Information</span>
            </el-menu-item>
            <el-menu-item index="5">
              <span>Shipping</span>
            </el-menu-item>
          </el-menu>
        </div>
      </el-col>
      <el-col :span="14">
        <div class="menu-div" v-show="activeIndex == '1'">
          <div class="product-title">
            <div>Basic information</div>
            <br />
          </div>
          <el-form
            ref="ruleFormRef"
            :model="ruleForm"
            status-icon
            :rules="rules"
            label-width="120px"
            label-position="top"
            class="demo-ruleForm"
          >
            <el-form-item label="Product name" prop="productName">
              <el-space fill>
                <el-alert type="info" :closable="false">
                  <text
                    >Recommended length: 25 characters or more, Category will be
                    identified automatically according to the product name</text
                  >
                </el-alert>
                <el-input
                  v-model="ruleForm.productName"
                  size="large"
                  autocomplete="off"
                />
              </el-space>
            </el-form-item>
            <el-form-item label="Category" prop="productCategory">
              <el-space fill>
                <el-alert type="info" :closable="false">
                  <text
                    >Some categories are invite-only and can't be selected, To add these
                    categories, click here toapply for category permission. Don't upload
                    prohibited or restricted products.</text
                  >
                </el-alert>
                <!-- <el-select v-model="ruleForm.category" class="m-2" placeholder="Select" size="large" style="width: 240px">
                  <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
                </el-select> -->
                <el-cascader
                  placeholder="Please input category"
                  v-model="ruleForm.productCategory"
                  size="large"
                  :options="category"
                  @change="handleChange"
                />
                <!-- <el-input v-model="ruleForm.productCategory" size="large" placeholder="Please input category" /> -->
              </el-space>
            </el-form-item>
            <el-form-item label="Brand" prop="brand">
              <el-space fill>
                <el-alert type="info" :closable="false">
                  <text
                    >Products with brand authorization are more likely to be recommended
                    on TikTok Shop. Apply for the brand authorization if your product is
                    qualified.</text
                  >
                </el-alert>
                <el-input
                  v-model="ruleForm.brand"
                  size="large"
                  placeholder="Please input brand"
                />
                <!-- <el-select v-model="ruleForm.brand" class="m-2" placeholder="Select" size="large" style="width: 240px">
                  <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
                </el-select> -->
              </el-space>
            </el-form-item>
            <el-form-item label="Product Attributes" prop="warrantyDuration">
              <el-row class="alignItems" :gutter="10">
                <el-col :span="5">
                  <div>&nbsp;&nbsp;Warranty Type</div>
                  <el-select
                    v-model="ruleForm.warrantyType"
                    placeholder="Select a suggested value"
                    size="large"
                  >
                    <el-option
                      v-for="item in options1"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                    />
                  </el-select>
                </el-col>
                <!-- <el-col :span="5">
                  <div>&nbsp;&nbsp;Length(m)</div>
                  <el-input v-model="input1" size="large" placeholder="Enter a custom value" />
                </el-col> -->
                <el-col :span="5">
                  <div>Warranty Duration</div>
                  <el-select
                    v-model="ruleForm.warrantyDuration"
                    placeholder="Select a suggested or custom"
                    size="large"
                  >
                    <el-option
                      v-for="item in options2"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                    />
                  </el-select>
                </el-col>
              </el-row>
            </el-form-item>
            <!-- <el-form-item label="Product Price" prop="productPrice">
              <el-space fill>
                
                <el-input v-model="ruleForm.productPrice" size="large" autocomplete="off"  type="number" />
              </el-space>
            </el-form-item> -->
          </el-form>
        </div>
        <div class="menu-div" v-if="activeIndex == '2'">
          <div class="product-title">
            <div>Media</div>
            <br />
          </div>
          <div class="product-title">
            <div>Product image</div>
            <div>
              It's recommended to incude at least 5 images to adequatey represent your
              product.
            </div>

            <el-row class="imgItem">
              <!-- <el-col :span="8"> -->
              <img
                class="uploadImg"
                v-show="!imageUrls[0]"
                :src="webImgUrls[0]"
                v-popover="popoverRef1"
                v-click-outside="onClickOutside"
              />
              <div class="img_div1" v-show="imageUrls[0]">
                <img :src="imageUrls[0]" class="uploadImg" />
                <div class="mask">
                  <el-icon :size="24" color="#FFFFFF" @click.stop="delImg(0)">
                    <Delete />
                  </el-icon>
                </div>
              </div>

              <!-- <img class="uploadImg imgOverModal" v-show="imageUrls[0]" :src="imageUrls[0]" /> -->
              <!-- </el-col> -->
              <!-- <el-col :span="10"> -->
              <div class="imgItem_check">
                <img
                  class="uploadImg_min"
                  v-show="!imageUrls[1]"
                  :src="webImgUrls[1]"
                  v-popover="popoverRef2"
                  v-click-outside="onClickOutside"
                />

                <div class="img_div" v-show="imageUrls[1]">
                  <img :src="imageUrls[1]" class="uploadImg_min" />
                  <div class="mask">
                    <el-icon :size="24" color="#FFFFFF" @click.stop="delImg(1)">
                      <Delete />
                    </el-icon>
                  </div>
                </div>
                <!-- <img class="uploadImg_min uploadImg_top" v-show="imageUrls[1]" :src="imageUrls[1]" /> -->

                <img
                  class="uploadImg_min"
                  v-show="!imageUrls[2]"
                  :src="webImgUrls[2]"
                  v-popover="popoverRef3"
                  v-click-outside="onClickOutside"
                />

                <div class="img_div" v-show="imageUrls[2]">
                  <img :src="imageUrls[2]" class="uploadImg_min" />
                  <div class="mask">
                    <el-icon :size="24" color="#FFFFFF" @click.stop="delImg(2)">
                      <Delete />
                    </el-icon>
                  </div>
                </div>
                <!-- <img class="uploadImg_min " v-show="imageUrls[2]" :src="imageUrls[2]" /> -->

                <img
                  class="uploadImg_min"
                  v-show="!imageUrls[3]"
                  :src="webImgUrls[3]"
                  v-popover="popoverRef4"
                  v-click-outside="onClickOutside"
                />

                <div class="img_div" v-show="imageUrls[3]">
                  <img :src="imageUrls[3]" class="uploadImg_min" />
                  <div class="mask">
                    <el-icon :size="24" color="#FFFFFF" @click.stop="delImg(3)">
                      <Delete />
                    </el-icon>
                  </div>
                </div>
                <!-- <img class="uploadImg_min" v-show="imageUrls[3]" :src="imageUrls[3]" /> -->

                <img
                  class="uploadImg_min"
                  v-show="!imageUrls[4]"
                  :src="webImgUrls[4]"
                  v-popover="popoverRef5"
                  v-click-outside="onClickOutside"
                />

                <div class="img_div" v-show="imageUrls[4]">
                  <img :src="imageUrls[4]" class="uploadImg_min" />
                  <div class="mask">
                    <el-icon :size="24" color="#FFFFFF" @click.stop="delImg(4)">
                      <Delete />
                    </el-icon>
                  </div>
                </div>
                <!-- <img class="uploadImg_min" v-show="imageUrls[4]" :src="imageUrls[4]" /> -->
                <!-- </el-col> -->
              </div>
            </el-row>

            <el-row :gutter="17" class="uploadImg_top">
              <el-col :span="6">
                <img
                  class="uploadImg_min"
                  v-show="!imageUrls[5]"
                  :src="webImgUrls[5]"
                  v-popover="popoverRef6"
                  v-click-outside="onClickOutside"
                />

                <div class="img_div" v-show="imageUrls[5]">
                  <img :src="imageUrls[5]" class="uploadImg_min" />
                  <div class="mask">
                    <el-icon :size="24" color="#FFFFFF" @click.stop="delImg(5)">
                      <Delete />
                    </el-icon>
                  </div>
                </div>
                <!-- <img class="uploadImg_min" v-show="imageUrls[5]" :src="imageUrls[5]" /> -->
              </el-col>
              <el-col :span="6">
                <img
                  class="uploadImg_min"
                  v-show="!imageUrls[6]"
                  :src="webImgUrls[6]"
                  v-popover="popoverRef7"
                  v-click-outside="onClickOutside"
                />

                <div class="img_div" v-show="imageUrls[6]">
                  <img :src="imageUrls[6]" class="uploadImg_min" />
                  <div class="mask">
                    <el-icon :size="24" color="#FFFFFF" @click.stop="delImg(6)">
                      <Delete />
                    </el-icon>
                  </div>
                </div>
                <!-- <img class="uploadImg_min" v-show="imageUrls[6]" :src="imageUrls[6]" /> -->
              </el-col>
              <el-col :span="6">
                <img
                  class="uploadImg_min"
                  v-show="!imageUrls[7]"
                  :src="webImgUrls[7]"
                  v-popover="popoverRef8"
                  v-click-outside="onClickOutside"
                />

                <div class="img_div" v-show="imageUrls[7]">
                  <img :src="imageUrls[7]" class="uploadImg_min" />
                  <div class="mask">
                    <el-icon :size="24" color="#FFFFFF" @click.stop="delImg(7)">
                      <Delete />
                    </el-icon>
                  </div>
                </div>
                <!-- <img class="uploadImg_min" v-show="imageUrls[7]" :src="imageUrls[7]" /> -->
              </el-col>
              <el-col :span="6">
                <img
                  class="uploadImg_min"
                  v-show="!imageUrls[8]"
                  :src="webImgUrls[8]"
                  v-popover="popoverRef9"
                  v-click-outside="onClickOutside"
                />

                <div class="img_div" v-show="imageUrls[8]">
                  <img :src="imageUrls[8]" class="uploadImg_min" />
                  <div class="mask">
                    <el-icon :size="24" color="#FFFFFF" @click.stop="delImg(8)">
                      <Delete />
                    </el-icon>
                  </div>
                </div>
                <!-- <img class="uploadImg_min" v-show="imageUrls[8]" :src="imageUrls[8]" /> -->
              </el-col>
            </el-row>
            <!-- <img
class="uploadImg" v-show="!imageUrl" :src="webImg1" v-popover="popoverRef"
              v-click-outside="onClickOutside" /> -->
            <!-- <img
class="uploadImg" v-show="!imageUrl" :src="webImg" v-popover="popoverRef"
              v-click-outside="onClickOutside" />
            <img
class="uploadImg" v-show="!imageUrl" :src="webImg" v-popover="popoverRef"
              v-click-outside="onClickOutside" />
            <img class="uploadImg" v-show="imageUrl" :src="imageUrl" /> -->

            <el-popover
              placement="top-start"
              ref="popoverRef1"
              trigger="click"
              virtual-triggering
              persistent
              popper-style="width: auto !important;"
            >
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                :data="{ id: '1' }"
                action="#"
                :http-request="submitUpload"
                list-type="picture"
                multiple
                :show-file-list="false"
                accept=".jpg,.png"
              >
                <el-button text>
                  Local file
                  <el-icon>
                    <Upload />
                  </el-icon>
                </el-button>
              </el-upload>

              <el-button text>
                Media center
                <el-icon>
                  <Picture />
                </el-icon>
              </el-button>
            </el-popover>
            <el-popover
              placement="top-start"
              ref="popoverRef2"
              trigger="click"
              virtual-triggering
              persistent
              popper-style="width: auto !important;"
            >
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                :data="{ id: '2' }"
                action="#"
                :http-request="submitUpload"
                list-type="picture"
                multiple
                :show-file-list="false"
                accept=".jpg,.png"
              >
                <el-button text>
                  Local file
                  <el-icon>
                    <Upload />
                  </el-icon>
                </el-button>
              </el-upload>

              <el-button text>
                Media center
                <el-icon>
                  <Picture />
                </el-icon>
              </el-button>
            </el-popover>
            <el-popover
              placement="top-start"
              ref="popoverRef3"
              trigger="click"
              virtual-triggering
              persistent
              popper-style="width: auto !important;"
            >
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                :data="{ id: '3' }"
                action="#"
                :http-request="submitUpload"
                list-type="picture"
                multiple
                :show-file-list="false"
                accept=".jpg,.png"
              >
                <el-button text>
                  Local file
                  <el-icon>
                    <Upload />
                  </el-icon>
                </el-button>
              </el-upload>

              <el-button text>
                Media center
                <el-icon>
                  <Picture />
                </el-icon>
              </el-button>
            </el-popover>
            <el-popover
              placement="top-start"
              ref="popoverRef4"
              trigger="click"
              virtual-triggering
              persistent
              popper-style="width: auto !important;"
            >
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                :data="{ id: '4' }"
                action="#"
                :http-request="submitUpload"
                list-type="picture"
                multiple
                :show-file-list="false"
                accept=".jpg,.png"
              >
                <el-button text>
                  Local file
                  <el-icon>
                    <Upload />
                  </el-icon>
                </el-button>
              </el-upload>

              <el-button text>
                Media center
                <el-icon>
                  <Picture />
                </el-icon>
              </el-button>
            </el-popover>
            <el-popover
              placement="top-start"
              ref="popoverRef5"
              trigger="click"
              virtual-triggering
              persistent
              popper-style="width: auto !important;"
            >
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                :data="{ id: '5' }"
                action="#"
                :http-request="submitUpload"
                list-type="picture"
                multiple
                :show-file-list="false"
                accept=".jpg,.png"
              >
                <el-button text>
                  Local file
                  <el-icon>
                    <Upload />
                  </el-icon>
                </el-button>
              </el-upload>

              <el-button text>
                Media center
                <el-icon>
                  <Picture />
                </el-icon>
              </el-button>
            </el-popover>
            <el-popover
              placement="top-start"
              ref="popoverRef6"
              trigger="click"
              virtual-triggering
              persistent
              popper-style="width: auto !important;"
            >
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                :data="{ id: '6' }"
                action="#"
                :http-request="submitUpload"
                list-type="picture"
                multiple
                :show-file-list="false"
                accept=".jpg,.png"
              >
                <el-button text>
                  Local file
                  <el-icon>
                    <Upload />
                  </el-icon>
                </el-button>
              </el-upload>

              <el-button text>
                Media center
                <el-icon>
                  <Picture />
                </el-icon>
              </el-button>
            </el-popover>
            <el-popover
              placement="top-start"
              ref="popoverRef7"
              trigger="click"
              virtual-triggering
              persistent
              popper-style="width: auto !important;"
            >
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                :data="{ id: '7' }"
                action="#"
                :http-request="submitUpload"
                list-type="picture"
                multiple
                :show-file-list="false"
                accept=".jpg,.png"
              >
                <el-button text>
                  Local file
                  <el-icon>
                    <Upload />
                  </el-icon>
                </el-button>
              </el-upload>

              <el-button text>
                Media center
                <el-icon>
                  <Picture />
                </el-icon>
              </el-button>
            </el-popover>
            <el-popover
              placement="top-start"
              ref="popoverRef8"
              trigger="click"
              virtual-triggering
              persistent
              popper-style="width: auto !important;"
            >
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                :data="{ id: '8' }"
                action="#"
                :http-request="submitUpload"
                list-type="picture"
                multiple
                :show-file-list="false"
                accept=".jpg,.png"
              >
                <el-button text>
                  Local file
                  <el-icon>
                    <Upload />
                  </el-icon>
                </el-button>
              </el-upload>

              <el-button text>
                Media center
                <el-icon>
                  <Picture />
                </el-icon>
              </el-button>
            </el-popover>
            <el-popover
              placement="top-start"
              ref="popoverRef9"
              trigger="click"
              virtual-triggering
              persistent
              popper-style="width: auto !important;"
            >
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                :data="{ id: '9' }"
                action="#"
                :http-request="submitUpload"
                list-type="picture"
                multiple
                :show-file-list="false"
                accept=".jpg,.png"
              >
                <el-button text>
                  Local file
                  <el-icon>
                    <Upload />
                  </el-icon>
                </el-button>
              </el-upload>

              <el-button text>
                Media center
                <el-icon>
                  <Picture />
                </el-icon>
              </el-button>
            </el-popover>
          </div>
          <!-- <div class="product-title">
            <div>Video</div>
            <div>Video aspect ratio should be between 9-16 to 16:9. Maximum file size: 100 MB.</div>

            <img
              v-if="!imageUrls[10]"
              class="uploadVideo"
              :src="videoImg"
              v-popover="popoverRef11"
              v-click-outside="onClickOutside1"
            />
            <div class="img_div" v-else>
              <video controls class="uploadImg_min">
                <source :src="imageUrls[10]" type="video/mp4" />
              </video>
              <div class="mask no-mask">
                <el-icon :size="24" color="#FFFFFF" @click.stop="delImg(10)">
                  <Delete />
                </el-icon>
              </div>
            </div>
            <el-popover
              placement="top-start"
              ref="popoverRef11"
              trigger="click"
              virtual-triggering
              persistent
              popper-style="width: auto !important;"
            >
              <el-upload
                v-model:file-list="fileList"
                class="upload-demo"
                :data="{ id: '11' }"
                action="#"
                :http-request="submitUpload"
                list-type="picture"
                multiple
                :show-file-list="false"
                accept=".mp4"
              >
                <el-button text>
                  Local file
                  <el-icon>
                    <Upload />
                  </el-icon>
                </el-button>
              </el-upload>
            </el-popover>
          </div> -->
        </div>
        <div class="menu-div" v-if="activeIndex == '3'">
          <div class="product-title">
            <div>Product Details</div>
            <br />
          </div>
          <div class="product-title">
            <div>Product description</div>
            <div>
              Recommended to provide a description of at least 200 characters long 
            </div>

            <Editor v-model:modelValue="ruleForm.description" height="300px" />
          </div>
        </div>
        <div class="menu-div" v-if="activeIndex == '4'">
          <div class="product-title">
            <div>Sales Information</div>
            <br />
          </div>
          <div class="product-title">
            <div>Pre-order <el-switch v-model="value1" /></div>
            <div>You can select or enter a shipping darys for sku.</div>
          </div>
          <div class="product-title">
            <div>Enable Variations <el-switch v-model="value2" /></div>
            <div>
              You can add variations if this product has options, like size or color.
            </div>
          </div>
          <div class="product-title" v-show="value2">
            <el-form
              v-for="(domain1, index1) in dynamicValidateForms.dynamicValidates"
              :key="index1"
              ref="formRef"
              :model="domain1"
              label-width="120px"
              class="demo-dynamic"
              label-position="top"
            >
              <el-form-item label="Variation Name">
                <el-input v-model="domain1.value.variationName" />
              </el-form-item>
              <el-form-item label="Option">
                <!-- <el-input v-model="domain1.value.option" /> -->
              </el-form-item>
              <el-form-item v-for="(domain, index) in domain1.value.options" :key="index">
                <el-row :gutter="20">
                  <el-col :span="20">
                    <el-input v-model="domain.value" />
                  </el-col>
                  <el-col :span="2">
                    <el-icon style="cursor: pointer">
                      <Delete @click="deleteDomain(domain1.key, domain.key)" />
                    </el-icon>
                  </el-col>
                </el-row>
              </el-form-item>
              <el-form-item>
                <el-button
                  @click="addDomain(domain1.key)"
                  bg
                  text
                  style="margin-bottom: 10px"
                  >+ Add another value</el-button
                >
              </el-form-item>
              <el-form-item>
                <!-- <el-button @click="addDomain" link type="primary">+ Add another value</el-button> -->
                <el-button @click="doneForm()" type="primary">Done</el-button>
                <el-button @click="deleteForm(domain1.key)" type="danger"
                  >Delete</el-button
                >
              </el-form-item>
            </el-form>
            <div style="margin-top: 10px; margin-bottom: 10px">
              <el-button @click="addVariation" link type="primary"
                >+ Add Variation</el-button
              >
            </div>
          </div>
          <div class="product-title" v-show="value2">
            <div style="margin-bottom: 10px">Variation List</div>
            <!-- <el-input v-model="ruleForm.specificationJson" placeholder="Please input" /> -->

            <el-table :data="tableData" border style="width: 70%">
              <!-- <el-table-column v-for="(domain, index) in dynamicValidateForms.dynamicValidates" :key="index" prop="date" :label="domain.value.variationName"  /> -->
              <el-table-column
                v-for="(domain, index) in dynamicValidateForms.dynamicValidates"
                :key="index"
                :prop="domain.key + 'opt'"
                :label="domain.value.variationName"
              >
                <!-- <template #default="scope">
                  {{scope.key}}
                </template> -->
              </el-table-column>

              <el-table-column label="Retail price" prop="retailPrice">
                <template #default="scope">
                  <el-input v-model="scope.row.retailPrice" type="number">
                    <template #prefix>$</template>
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column label="Quantity" prop="quantity">
                <template #default="scope">
                  <el-input v-model="scope.row.quantity" type="number" />
                </template>
              </el-table-column>
              <el-table-column label="Seller SKU" prop="sellerSKU">
                <template #default="scope">
                  <el-input v-model="scope.row.sellerSKU" />
                </template>
              </el-table-column>
            </el-table>
          </div>
          
        </div>
        <div class="menu-div" v-if="activeIndex == '5'">
          <div class="product-title">
            <div>Shipping</div>
            <br />
          </div>
          <div class="product-title">
            <div style="margin-bottom: 10px">Weight with Package</div>
            <!-- <div>&nbsp;</div> -->
            <!-- <el-input v-model="input" placeholder="Please input" /> -->
            <el-input
              v-model="ruleForm.packageWeightValue"
              placeholder="Enter the product welght"
            >
              <template #prepend>
                <el-select
                  v-model="ruleForm.packageWeightUnit"
                  placeholder="Select"
                  style="width: 115px"
                >
                  <el-option label="Grame（g）" value="1" />
                  <el-option label="Kilograms（kg）" value="2" />
                </el-select>
              </template>
            </el-input>
          </div>
          <div class="product-title">
            <div>Product Dimensions</div>
            <div>
              Ensure the box weight and dimensions are accurate as they wil be used to
              calculate the shipping fees and shipping method，Exampe
            </div>
            <el-row :gutter="20">
              <el-col :span="8">
                <el-input v-model="height" placeholder="Height">
                  <template #append>.cm</template>
                </el-input>
              </el-col>
              <el-col :span="8">
                <el-input v-model="width" placeholder="Width">
                  <template #append>.cm</template>
                </el-input>
              </el-col>
              <el-col :span="8">
                <el-input v-model="length" placeholder="Length">
                  <template #append>.cm</template>
                </el-input>
              </el-col>
            </el-row>
            <!-- <el-input v-model="input" placeholder="Please input" /> -->
          </div>
          <div class="product-title">
            <div>Delivery options</div>
            <!-- <el-input v-model="input" placeholder="Please input" /> -->
            <el-radio-group v-model="ruleForm.deliveryOptions">
              <el-radio :label="1">Defauit</el-radio>
              <el-radio :label="2">Custom</el-radio>
            </el-radio-group>
          </div>
          <div class="product-title">
            <div>Estimated Shipping Fee</div>
            <div>
              The shipping fee will be estimated based on product weight and dimensions.
            </div>
          </div>
          <div class="product-title">
            <div>
              Cash on Delivery <el-switch v-model="ruleForm.deliveryOptionsCustom" />
            </div>
          </div>
        </div>
      </el-col>
      <el-col :span="4">
        <div class="menu-div">
          <div class="product-title">
            <div>Preview</div>
            <br />
          </div>
          <div class="product-title">
            <div>Product details</div>
            <br />
          </div>
          <img class="cover" v-show="!imageUrls[0]" :src="coverImg" />
          <img class="cover" v-show="imageUrls[0]" :src="imageUrls[0]" />
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script lang="ts" setup>
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import * as TikTokApi from "@/api/tiktok/product";
const { query } = useRoute(); // 查询参数

import videoImg from "@/assets/imgs/tiktok/1707297514736.jpg";
import coverImg from "@/assets/imgs/tiktok/1708503089880.jpg";

import webImg1 from "@/assets/imgs/tiktok/1708487256763.jpg";
import webImg2 from "@/assets/imgs/tiktok/1708487273884.jpg";
import webImg3 from "@/assets/imgs/tiktok/1708487292380.jpg";
import webImg4 from "@/assets/imgs/tiktok/1708487340830.jpg";
import webImg5 from "@/assets/imgs/tiktok/1708487402047.jpg";
import webImg6 from "@/assets/imgs/tiktok/1708487438448.jpg";
import webImg7 from "@/assets/imgs/tiktok/1708487474063.jpg";
import webImg8 from "@/assets/imgs/tiktok/1708487504794.jpg";
import webImg9 from "@/assets/imgs/tiktok/1708495312280.jpg";
import uploadImage from "@/assets/imgs/tiktok/uploadImage.jpg";

import casData from "@/assets/map/json/mock.json";

import { Picture, Upload, Delete, Edit } from "@element-plus/icons-vue";

import {
  ClickOutside as vClickOutside,
  ElNotification,
  FormInstance,
  FormRules,
  ElLoading,
  ElMessage,
} from "element-plus";

const ruleFormRef = ref<FormInstance>();

defineOptions({ name: "CarriagePlate" });

const { push } = useRouter();

const category: any = ref([]);
/** 初始化 **/
onMounted(async () => {
  if (query.from == undefined) {
    query.from = "add";
  }
  // console.log(casData)
  let l1 = -1;
  let l2 = -1;

  // let ld2 = [];
  casData.forEach((element) => {
    if (element["一级类目"]) {
      // let d1 = { value: element['序号'], label: element['一级类目'], children: [] };
      let d1 = { value: element["一级类目"], label: element["一级类目"], children: [] };

      category.value.push(d1);
      l1++;

      l2 = 0;
      // let d2 = { value: element['序号'], label: element['二级类目'], children: [] };
      let d2 = { value: element["二级类目"], label: element["二级类目"], children: [] };

      category.value[l1]["children"].push(d2);

      // let d3 = { value: element['序号'], label: element['三级类目'] };
      let d3 = { value: element["三级类目"], label: element["三级类目"] };

      category.value[l1]["children"][l2]["children"].push(d3);
    }

    if (!element["一级类目"] && element["二级类目"] && element["三级类目"]) {
      // let d2 = { value: element['序号'], label: element['二级类目'], children: [] };
      let d2 = { value: element["二级类目"], label: element["二级类目"], children: [] };

      category.value[l1]["children"].push(d2);

      l2++;
      // let d3 = { value: element['序号'], label: element['三级类目'] };
      let d3 = { value: element["三级类目"], label: element["三级类目"] };

      category.value[l1]["children"][l2]["children"].push(d3);
    }

    if (!element["一级类目"] && !element["二级类目"] && element["三级类目"]) {
      // let d3 = { value: element['序号'], label: element['三级类目'], children: [] };
      let d3 = { value: element["三级类目"], label: element["三级类目"], children: [] };

      category.value[l1]["children"][l2]["children"].push(d3);
    }
  });
  // console.log(category.value)
});

const value1 = ref(false);

const value2 = ref(false);
// const value3 = ref(false)

const height = ref("");
const width = ref("");
const length = ref("");

// const select = ref('')

const fileList: any = ref([]);
// const descriptionRef = ref('')
// const attributes_value1 = ref('1')
// const attributes_value2 = ref('1')
// const options = [
//   {
//     value: '1',
//     label: '& Zelscentfashion',
//   },
//   {
//     value: '2',
//     label: '&1977',
//   },
//   {
//     value: '3',
//     label: '&a86',
//   },
//   {
//     value: '4',
//     label: '&abc',
//   },
//   {
//     value: '5',
//     label: '&acecook',
//   },
// ]
const options1 = [
  {
    value: 1,
    label: "Manufacturer Warrenty",
  },
  {
    value: 2,
    label: "International Warranty",
  },
  {
    value: 3,
    label: "Supplier Warranty",
  },
  {
    value: 4,
    label: "No",
  },
];
const options2 = [
  {
    value: 1,
    label: "1 Month",
  },
  {
    value: 2,
    label: "12 Months",
  },
  {
    value: 3,
    label: "2 Months",
  },
  {
    value: 4,
    label: "24 Months",
  },
  {
    value: 5,
    label: "3 Months",
  },
];

const delImg = (index) => {
  console.log(index + "_11111111");
  imageUrls.value[index] = "";
};

const handleChange = (value) => {
  console.log(value);
};

const imageUrl: any = ref("");

const webImgUrls: any = ref([
  webImg1,
  webImg2,
  webImg3,
  webImg4,
  webImg5,
  webImg6,
  webImg7,
  webImg8,
  webImg9,
]);
const imageUrls: any = ref(["", "", "", "", "", "", "", "", ""]);

const activeIndex: any = ref("1");

const handleSelect = (key: string, keyPath: string[]) => {
  // console.log(key, keyPath)
  activeIndex.value = key;
};

const popoverRef1 = ref();
const popoverRef2 = ref();
const popoverRef3 = ref();
const popoverRef4 = ref();
const popoverRef5 = ref();
const popoverRef6 = ref();
const popoverRef7 = ref();
const popoverRef8 = ref();
const popoverRef9 = ref();
// const popoverRef11 = ref()
const onClickOutside = () => {
  unref(popoverRef1).popperRef?.delayHide?.();
  unref(popoverRef2).popperRef?.delayHide?.();
  unref(popoverRef3).popperRef?.delayHide?.();
  unref(popoverRef4).popperRef?.delayHide?.();
  unref(popoverRef5).popperRef?.delayHide?.();
  unref(popoverRef6).popperRef?.delayHide?.();
  unref(popoverRef7).popperRef?.delayHide?.();
  unref(popoverRef8).popperRef?.delayHide?.();
  unref(popoverRef9).popperRef?.delayHide?.();
};

// const onClickOutside1 = () => {
//   unref(popoverRef11).popperRef?.delayHide?.()
// }

const submitUpload = async (file) => {
  popoverRef1.value.hide();
  popoverRef2.value.hide();
  popoverRef3.value.hide();
  popoverRef4.value.hide();
  popoverRef5.value.hide();
  popoverRef6.value.hide();
  popoverRef7.value.hide();
  popoverRef8.value.hide();
  popoverRef9.value.hide();

  // popoverRef11.value.hide()
  console.log(file);
  const loading = ElLoading.service({
    lock: true,
    text: "上传中...",
    background: "rgba(0, 0, 0, 0.7)",
  });

  if (file.data) {
    // delImgFun(file.data)
  }
  let data = await TikTokApi.uploadFile(
    {
      file: file.file,
      path: file.name,
    },
    (progressEvent) => {
      // console.log(progressEvent)
      let p = Number(((progressEvent.loaded / progressEvent.total) * 100).toFixed(2));
      loading.setText("上传中" + p + "%");
      if (p == 100) {
        loading.close();
      }
    }
  );

  console.log(data.data.url);
  imageUrl.value = data.data.url;

  imageUrls.value[file.data.id - 1] = data.data.url;
  webImgUrls.value[file.data.id] = uploadImage;

  // let d: any = {
  // id: file.data.id,
  // url: data.data.url,
  // fileId: data.data.id
  // }
  // ruleForm.imgList.push(imageUrls.value.join(','))
  // console.log(ruleForm.imgList)
  // onClickOutside1();
};

// const delImgFun = (fileId: any) => {
//   ruleForm.imgStr = ruleForm.imgStr.filter((word: any) => word.fileId != fileId)
// }

// const loading = ref(true) // 列表的加载中
// const total = ref(0) // 列表的总页数
// const list = ref([]) // 列表的数据
// const queryParams = reactive({
//   pageNo: 1,
//   pageSize: 10,
//   name: ''
// })

const ruleForm = reactive({
  productName: "",
  productCategory: "",
  brand: "",
  attributes: "",
  imgList: [],
  description: "",
  deliveryOptions: 1,
  packageWeightValue: "",
  packageWeightUnit: "",
  specificationJson: "",
  dimensions: "",
  deliveryOptionsCustom: false,
  warrantyType: 1,
  warrantyDuration: 1,
  productPrice: "",
});

const rules = reactive<FormRules<typeof ruleForm>>({
  productName: [
    { required: true, message: "Please input Product name", trigger: "blur" },
  ],
  productCategory: [
    { required: true, message: "Please select category", trigger: "blur" },
  ],
  brand: [{ required: true, message: "Please select brand", trigger: "blur" }],
  attributes: [{ required: true, message: "Please input attributes", trigger: "blur" }],
});

const submitForm = async (formEl: FormInstance | undefined, states) => {
  if (!formEl) return;

  const valid = await formEl.validate();
  if (!valid) {
    console.log("error submit!");
    ElMessage({
      message: "Please input information.",
      type: "warning",
    });
    return;
  }

  // 保存
  if (states == 0) {
    ElNotification({
      message: "Success",
      type: "success",
    });
  }
  // 提交
  if (states == 1) {
    if (imageUrls.value.length == 0) {
      ElMessage({
        message: "Please input product image.",
        type: "warning",
      });
      return;
    }

    if (!ruleForm.description) {
      ElMessage({
        message: "Please input description.",
        type: "warning",
      });
      return;
    }

    if (!ruleForm.packageWeightValue || !ruleForm.packageWeightUnit) {
      ElMessage({
        message: "Please input weight with package.",
        type: "warning",
      });
      return;
    }

    if (!height.value || !width.value || !length.value) {
      ElMessage({
        message: "Please input product dimensions.",
        type: "warning",
      });
      return;
    }
    console.log(dynamicValidateForms.dynamicValidates, tableData.value);
    ruleForm.imgList = imageUrls.value;
    ruleForm.productCategory = ruleForm.productCategory?.join(",");
    ruleForm.specificationJson = JSON.stringify([
      dynamicValidateForms.dynamicValidates,
      tableData.value,
    ]);
    ruleForm.dimensions = height.value + "," + width.value + "," + length.value;
    console.log("submit!", ruleForm, states);

    // localStorage.setItem("preOrderList", preOrderList);

    if (query.id) ruleForm.id = query.id;

    if (query.from == "add") {
      await TikTokApi.queryProdecCreate(ruleForm);
    } else if (query.from == "edit") {
      await TikTokApi.queryProdectUpdate(ruleForm);
    }

    ElMessage({
      message: "submit success.",
      type: "success",
    });

    push({
      path: "/successTikTok",
    });
  }
};

// const resetForm = (formEl: FormInstance | undefined) => {
//   if (!formEl) return
//   formEl.resetFields()
// }

const goBack = () => {
  push({
    path: "/products/index",
  });
};

/** 查询列表 */
// const getList = async () => {
//   loading.value = true
//   try {
//     const data = await TikTokApi.queryProdectPage(queryParams)
//     list.value = data.list
//     total.value = data.total
//   } finally {
//     loading.value = false
//   }
// }

/** 初始化 **/
onMounted(async () => {
  // await getList()
  if (query.id) {
    const data = await TikTokApi.queryProdectGet(query.id);
    console.log(data);
    ruleForm.productName = data.productName;
    ruleForm.productCategory = data.productCategory.split(",").map((item) => item.trim());
    console.log(data.productCategory);
    console.log(ruleForm.productCategory);
    ruleForm.brand = data.brand;

    if (data.specificationJson) {
      value2.value = true;
      console.log(JSON.parse(data.specificationJson)[0]);
      dynamicValidateForms.dynamicValidates = JSON.parse(data.specificationJson)[0];
      tableData.value = JSON.parse(data.specificationJson)[1];
      console.log(tableData.value);
    }

    ruleForm.packageWeightUnit = data.packageWeightUnit;
    ruleForm.packageWeightValue = data.packageWeightValue;
    height.value = data.dimensions.split(",")[0];
    width.value = data.dimensions.split(",")[1];
    length.value = data.dimensions.split(",")[2];
    ruleForm.deliveryOptions = data.deliveryOptions;
    ruleForm.deliveryOptionsCustom = data.deliveryOptionsCustom == "true";

    ruleForm.warrantyType = data.warrantyType;
    ruleForm.warrantyDuration = data.warrantyDuration;

    ruleForm.description = data.description;
    // ruleForm.attributes = data.attributes;

    if (data.productImages) {
      imageUrls.value = data.productImages.split(",");
    }
    // ruleForm.imgStr = data.imgStr;
  }
});

// const handleEdit = async (record: any) => {
//   // console.log(record)
//   await TikTokApi.freightSetDefault(record.id, record.isDefault == 0 ? 1 : 0)
//   ElNotification({
//     title: '成功',
//     message: '执行成功',
//     type: 'success'
//   })
//   await getList()
// }

// const handleDelete = async (record: any) => {
//   console.log(record)
//   await TikTokApi.templateDelete(record.id)
//   ElNotification({
//     title: '成功',
//     message: '删除成功',
//     type: 'success'
//   })
//   await getList()
// }

// const handleSelectionChange = (val: User[]) => {
//   multipleSelection.value = val
// }

// const createPlate = (id) => {
//   push({
//     path: '/smtMasMg/add',
//     query: { id: id }
//   })
// }

const tableData: any = ref([]);

let dynamicValidateForms = reactive<{
  dynamicValidates: DomainItemArr[];
}>({
  dynamicValidates: [],
});

const preOrderList = [
  {
    retailPrice: "",
    quantity: "",
    selling: "",
    sellerSKU: "",
  },
];

// const dynamicValidateForm = reactive<{
//   options: DomainItem[]
//   variationName: string
//   option: string
// }>({
//   options: [],
//   variationName: '',
//   option: '',
// })

interface DomainItem {
  key: number;
  value: string;
}
interface DomainItems {
  options: DomainItem[];
  variationName: string;
  // option: string
}
interface DomainItemArr {
  key: number;
  value: DomainItems;
}
const input1 = ref("0");
const input2 = ref("");

const addVariation = () => {
  let obj = {
    key: Date.now(),
    value: {
      options: [
        {
          key: Date.now(),
          value: "",
        },
      ],
      variationName: "",
      // option: '',
    },
  };
  dynamicValidateForms.dynamicValidates.push(obj);
  // tableData.value.push(
  //   {
  //     retailPrice: '',
  //     quantity: '',
  //     sellerSKU: '',
  //   }
  // )
};

const addDomain = (key) => {
  // console.log(dynamicValidateForms)
  // console.log(key)
  const result: any = dynamicValidateForms.dynamicValidates.find(
    (item) => item.key == key
  );
  // console.log(result)
  result.value.options.push({
    key: Date.now(),
    value: "",
  });
  // console.log(dynamicValidateForms)
};

const deleteForm = (key) => {
  let result = dynamicValidateForms.dynamicValidates.filter((item) => item.key != key);
  dynamicValidateForms.dynamicValidates = result;
};

const deleteDomain = (key1, key) => {
  let result1: any = dynamicValidateForms.dynamicValidates.find(
    (item1) => item1.key == key1
  );
  // console.log(result1);
  let result = result1.value.options.filter((item) => item.key != key);
  if (result.length < 1) {
    ElMessage({
      message: "Keep at least one option.",
      type: "warning",
    });
  } else {
    result1.value.options = result;
  }
  // console.log(result1);
};

const doneForm = () => {
  // let result = dynamicValidateForms.dynamicValidates.find((item) => item.key == key);
  // console.log(result)

  // delete tableData.value[result.key + 'opt'];
  // tableData.value.filter((item, index) => {
  //   return delete item[result.key + 'opt']
  // });
  // console.log(dynamicValidateForms.dynamicValidates)
  tableData.value = [];
  dynamicValidateForms.dynamicValidates.forEach((item, index) => {
    // console.log(item.value, item.value.options, tableData.value.length)
    // console.log(tableData.value.length, index)
    if (tableData.value.length > 0 && index > 0) {
      tableData.value.forEach((item1, index1) => {
        item.value.options.forEach((item2, index2) => {
          console.log(item1, item2);
          // if ((index1 + 1) > item.value.options.length) {
          //   item1[item.key + 'opt'] = item.value.options[index - 1].value;
          // }
          // else {
          // item1[item.key + 'opt'] = item.value.options[index].value;
          // }
          if (index2 > 0) {
            var obj2 = JSON.parse(JSON.stringify(item1)); //Object.create(item1);
            obj2[item.key + "opt"] = item2.value;
            tableData.value.push(obj2);
          } else {
            item1[item.key + "opt"] = item2.value;

            var obj2 = JSON.parse(JSON.stringify(item1)); //Object.create(item1);
            obj2[item.key + "opt"] = item2.value;
            // tableData.value.push(obj2)
          }
        });
      });
    } else {
      item.value.options.forEach((item1) => {
        let obj = {
          sort: item1.value,
          retailPrice: "RM",
          quantity: "",
          sellerSKU: "",
        };
        obj[item.key + "opt"] = item1.value;
        tableData.value.push(obj);
      });
    }
  });

  // 根据category属性分类排序
  tableData.value.sort((a, b) => {
    if (a.sort < b.sort) {
      return -1;
    }
    if (a.sort > b.sort) {
      return 1;
    }
    return 0;
  });
};
</script>

<style scoped lang="less">
:deep(.el-form-item__content) {
  display: block;
  width: 100%;
}

:deep(.demo-dynamic .el-form-item) {
  margin-bottom: 0px;
}

.demo-dynamic {
  background: #f2f2f2;
  padding: 15px;
  border-radius: 5px;
  width: 500px;
}

.main-content {
  font-size: 14px;
  color: #363636;
  margin-top: 20px;
  min-height: 500px;
}

.product-title {
  display: flex;
  flex-direction: column;
  align-items: flex-start;

  // margin: 12px 0;
  > div {
    font-weight: bold;
    font-size: 18px;
  }

  div:nth-child(2) {
    color: #9a9a9a;
    font-size: 12px;
    margin-bottom: 10px;
  }
}

.table-cls {
  padding: 10px 20px 20px;
}

.head_cp {
  // width: 400px;
  margin-left: 10px;
  display: flex;

  img {
    width: 100px;
  }

  .cp_describe {
    width: 240px;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    margin-left: 10px;
    align-items: flex-start;

    > span:first-child {
      color: #000;
      font-weight: 500;
      white-space: nowrap;
      overflow: hidden;
      text-overflow: ellipsis;
      word-wrap: break-word;
    }
  }
}

.add-cls {
  padding: 6px 10px;
  padding-bottom: 9px;
  font-size: 12px;
  margin-left: 30px;
  background: #2d80dd;
  border-radius: 5px;
  color: #fff;
  cursor: pointer;
}

:deep(.el-card__body) {
  padding: 0;
}

:deep(.el-table th.el-table__cell) {
  color: #000;
}

:deep(.el-table tr) {
  color: #000;
}

:deep(.el-card) {
  border: none;
  background: rgba(255, 255, 255, 0);
}

.searchBox {
  padding: 20px;
  background-color: white;
  margin-top: 30px;
}

.f-cls {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}

.label {
  margin-top: 20px;

  span {
    margin-right: 30px;
    font-weight: bold;
  }

  img {
    width: 100%;
  }

  div:nth-child(2) {
    text-align: right;
  }
}

.input-with-select {
  width: 350px;
}

:deep(.el-select) {
  // width: 180px !important;
}

.menu-div {
  padding: 20px;
  width: 100%;

  background-color: white;
  margin-top: 10px;
  border-radius: 10px;
}

:deep(.el-menu) {
  border: none;
}

.alignItems {
  align-items: center;
}

.uploadImg {
  width: 316px;
  height: 310px;
  padding: 2px;
  // margin-top: 9px;
  // min-height: 300px;
  // min-width: 300px;
  // margin-top: 10px;
  // margin-bottom: 30px;
}

.uploadImg_min {
  width: 149px;
  height: 143px;
  // margin-left: 5px;
  // margin-top: 10px;
}

.uploadImg_top {
  margin-top: 10px;
  // margin-left: 3px;
}

.uploadVideo {
  width: 150px;
  margin-top: 10px;
}

.cover {
  width: 100%;
}

.imgItem {
  // width: 1280px;
  display: flex;
  align-items: center;
}

.imgItem_check {
  display: flex;
  flex-wrap: wrap;
  flex-direction: row;
  width: 340px;
  justify-content: space-evenly;
  align-content: space-around;
  height: 320px;
}

.img_div {
  // border-radius: 10px;
  display: block;
  position: relative;
  margin-bottom: 0px !important;
  height: 144px;
}

.img_div1 {
  // border-radius: 10px;
  display: block;
  position: relative;
  margin-bottom: 0px !important;
  height: 310px;
}

.imgCSS {
  height: 100%;
  width: 100%;
  // border-radius: 10px;
  display: block;
  cursor: pointer;
}

.mask {
  position: absolute;
  background: rgba(101, 101, 101, 0.6);
  color: #ffffff;
  opacity: 0;
  top: 0;
  right: 0;
  width: 100%;
  height: 100%;
  // border-radius: 10px;
  // pointer-events: none;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 0px !important;
  cursor: pointer;
}
.no-mask {
  background: transparent;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 20px;
  height: 20px;
}
.mask h3 {
  text-align: center;
  margin-top: 25%;
}

.img_div:hover .mask {
  opacity: 1;
}

.img_div1:hover .mask {
  opacity: 1;
}
</style>
