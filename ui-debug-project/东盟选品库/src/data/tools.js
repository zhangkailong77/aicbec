// 注意：我们现在导出的不再是 tools，而是 toolGroups
export const toolGroups = [
  {
    id: 'group0',
    title: '文莱',
    updateTime: '2025-07-19',
    tools: [
      {
        id: 1,
        name: '白咖啡（White Coffee）',
        description: '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
        image: '../assets/images/马来-白咖啡.png', //卡片显示的图片
        tags: ['早餐', '下午茶', '办公休闲'],
        details: {
          title: '白咖啡（White Coffee）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-白咖啡.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '选用优质咖啡豆，香浓顺口',
            '低温烘焙，保留天然风味',
            '即溶速溶，冲泡方便',
            '经典马来风味，办公居家必备',
          ],
        }
      },
      {
        id: 2,
        name: '椰子油（Virgin Coconut Oil）',
        description:
          '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
        image: '../assets/images/马来-椰子油.png',
        tags: ['烹饪用油', '美容护理', '护肤按摩'],
        details: {
          title: '椰子油（Virgin Coconut Oil）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-椰子油.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '冷压工艺，保留天然营养',
            '食用&美容双用途',
            '轻盈不腻，适合日常护理',
            '含天然抗氧化成分，支持健康饮食',
          ],
        }
      },
      {
        id: 3,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
      {
        id: 4,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
    ],
  },
  {
    id: 'group1',
    title: '柬埔寨',
    updateTime: '2025-07-19',
    tools: [
      {
        id: 1,
        name: '白咖啡（White Coffee）',
        description: '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
        image: '../assets/images/马来-白咖啡.png', //卡片显示的图片
        tags: ['早餐', '下午茶', '办公休闲'],
        details: {
          title: '白咖啡（White Coffee）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-白咖啡.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '选用优质咖啡豆，香浓顺口',
            '低温烘焙，保留天然风味',
            '即溶速溶，冲泡方便',
            '经典马来风味，办公居家必备',
          ],
        }
      },
      {
        id: 2,
        name: '椰子油（Virgin Coconut Oil）',
        description:
          '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
        image: '../assets/images/马来-椰子油.png',
        tags: ['烹饪用油', '美容护理', '护肤按摩'],
        details: {
          title: '椰子油（Virgin Coconut Oil）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-椰子油.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '冷压工艺，保留天然营养',
            '食用&美容双用途',
            '轻盈不腻，适合日常护理',
            '含天然抗氧化成分，支持健康饮食',
          ],
        }
      },
      {
        id: 3,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
      {
        id: 4,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
    ],
  },
  {
    id: 'group2',
    title: '印度尼西亚',
    updateTime: '2025-07-19',
    tools: [
      {
        id: 1,
        name: '白咖啡（White Coffee）',
        description: '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
        image: '../assets/images/马来-白咖啡.png', //卡片显示的图片
        tags: ['早餐', '下午茶', '办公休闲'],
        details: {
          title: '白咖啡（White Coffee）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-白咖啡.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '选用优质咖啡豆，香浓顺口',
            '低温烘焙，保留天然风味',
            '即溶速溶，冲泡方便',
            '经典马来风味，办公居家必备',
          ],
        }
      },
      {
        id: 2,
        name: '椰子油（Virgin Coconut Oil）',
        description:
          '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
        image: '../assets/images/马来-椰子油.png',
        tags: ['烹饪用油', '美容护理', '护肤按摩'],
        details: {
          title: '椰子油（Virgin Coconut Oil）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-椰子油.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '冷压工艺，保留天然营养',
            '食用&美容双用途',
            '轻盈不腻，适合日常护理',
            '含天然抗氧化成分，支持健康饮食',
          ],
        }
      },
      {
        id: 3,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
      {
        id: 4,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
    ],
  },
  {
    id: 'group3',
    title: '老挝',
    updateTime: '2025-07-19',
    tools: [
      {
        id: 1,
        name: '白咖啡（White Coffee）',
        description: '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
        image: '../assets/images/马来-白咖啡.png', //卡片显示的图片
        tags: ['早餐', '下午茶', '办公休闲'],
        details: {
          title: '白咖啡（White Coffee）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-白咖啡.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '选用优质咖啡豆，香浓顺口',
            '低温烘焙，保留天然风味',
            '即溶速溶，冲泡方便',
            '经典马来风味，办公居家必备',
          ],
        }
      },
      {
        id: 2,
        name: '椰子油（Virgin Coconut Oil）',
        description:
          '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
        image: '../assets/images/马来-椰子油.png',
        tags: ['烹饪用油', '美容护理', '护肤按摩'],
        details: {
          title: '椰子油（Virgin Coconut Oil）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-椰子油.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '冷压工艺，保留天然营养',
            '食用&美容双用途',
            '轻盈不腻，适合日常护理',
            '含天然抗氧化成分，支持健康饮食',
          ],
        }
      },
      {
        id: 3,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
      {
        id: 4,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
    ],
  },
  {
    id: 'group4',
    title: '马来西亚',
    updateTime: '2025-07-19',
    tools: [
      {
        id: 1,
        name: '白咖啡（White Coffee）',
        description: '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
        image: '../assets/images/马来-白咖啡.png', //卡片显示的图片
        tags: ['早餐', '下午茶', '办公休闲'],
        details: {
          title: '白咖啡（White Coffee）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-白咖啡.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '选用优质咖啡豆，香浓顺口',
            '低温烘焙，保留天然风味',
            '即溶速溶，冲泡方便',
            '经典马来风味，办公居家必备',
          ],
        }
      },
      {
        id: 2,
        name: '椰子油（Virgin Coconut Oil）',
        description:
          '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
        image: '../assets/images/马来-椰子油.png',
        tags: ['烹饪用油', '美容护理', '护肤按摩'],
        details: {
          title: '椰子油（Virgin Coconut Oil）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-椰子油.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '冷压工艺，保留天然营养',
            '食用&美容双用途',
            '轻盈不腻，适合日常护理',
            '含天然抗氧化成分，支持健康饮食',
          ],
        }
      },
      {
        id: 3,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
      {
        id: 3,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
    ],
  },
  {
    id: 'group5',
    title: '缅甸',
    updateTime: '2025-07-19',
    tools: [
      {
        id: 1,
        name: '白咖啡（White Coffee）',
        description: '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
        image: '../assets/images/马来-白咖啡.png', //卡片显示的图片
        tags: ['早餐', '下午茶', '办公休闲'],
        details: {
          title: '白咖啡（White Coffee）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-白咖啡.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '选用优质咖啡豆，香浓顺口',
            '低温烘焙，保留天然风味',
            '即溶速溶，冲泡方便',
            '经典马来风味，办公居家必备',
          ],
        }
      },
      {
        id: 2,
        name: '椰子油（Virgin Coconut Oil）',
        description:
          '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
        image: '../assets/images/马来-椰子油.png',
        tags: ['烹饪用油', '美容护理', '护肤按摩'],
        details: {
          title: '椰子油（Virgin Coconut Oil）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-椰子油.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '冷压工艺，保留天然营养',
            '食用&美容双用途',
            '轻盈不腻，适合日常护理',
            '含天然抗氧化成分，支持健康饮食',
          ],
        }
      },
      {
        id: 3,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
      {
        id: 4,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
    ],
  },
  {
    id: 'group6',
    title: '菲律宾',
    updateTime: '2025-07-19',
    tools: [
      {
        id: 1,
        name: '白咖啡（White Coffee）',
        description: '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
        image: '../assets/images/马来-白咖啡.png', //卡片显示的图片
        tags: ['早餐', '下午茶', '办公休闲'],
        details: {
          title: '白咖啡（White Coffee）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-白咖啡.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '选用优质咖啡豆，香浓顺口',
            '低温烘焙，保留天然风味',
            '即溶速溶，冲泡方便',
            '经典马来风味，办公居家必备',
          ],
        }
      },
      {
        id: 2,
        name: '椰子油（Virgin Coconut Oil）',
        description:
          '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
        image: '../assets/images/马来-椰子油.png',
        tags: ['烹饪用油', '美容护理', '护肤按摩'],
        details: {
          title: '椰子油（Virgin Coconut Oil）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-椰子油.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '冷压工艺，保留天然营养',
            '食用&美容双用途',
            '轻盈不腻，适合日常护理',
            '含天然抗氧化成分，支持健康饮食',
          ],
        }
      },
      {
        id: 3,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
      {
        id: 4,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
    ],
  },
  {
    id: 'group7',
    title: '新加坡',
    updateTime: '2025-07-19',
    tools: [
      {
        id: 1,
        name: '白咖啡（White Coffee）',
        description: '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
        image: '../assets/images/马来-白咖啡.png', //卡片显示的图片
        tags: ['早餐', '下午茶', '办公休闲'],
        details: {
          title: '白咖啡（White Coffee）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '源自马来西亚怡保的经典白咖啡，采用优质阿拉比卡咖啡豆低温烘焙工艺，保留醇香与顺滑口感，加入淡奶调和，香浓丝滑，口感柔和不苦涩。适合日常饮用，轻松冲泡，一杯尽享马来风味。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-白咖啡.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '选用优质咖啡豆，香浓顺口',
            '低温烘焙，保留天然风味',
            '即溶速溶，冲泡方便',
            '经典马来风味，办公居家必备',
          ],
        }
      },
      {
        id: 2,
        name: '椰子油（Virgin Coconut Oil）',
        description:
          '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
        image: '../assets/images/马来-椰子油.png',
        tags: ['烹饪用油', '美容护理', '护肤按摩'],
        details: {
          title: '椰子油（Virgin Coconut Oil）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-椰子油.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '冷压工艺，保留天然营养',
            '食用&美容双用途',
            '轻盈不腻，适合日常护理',
            '含天然抗氧化成分，支持健康饮食',
          ],
        }
      },
      {
        id: 3,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
      {
        id: 4,
        name: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
        description:
          '马来西亚经典美食肉骨茶调料包，精选多种草本香料，如当归、枸杞、八角、桂皮等，配方地道，香味浓郁。只需加入猪肉或鸡肉，简单煮制，即可在家享用正宗马来风味。',
        image: '../assets/images/马来-肉骨茶香料.png',
        tags: ['家庭聚餐', '节日宴席', '特色美食体验'],
        details: {
          title: '肉骨茶调料包（Bak Kut Teh Spice Mix）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '马来西亚原产冷压初榨椰子油，100%天然无添加，富含中链脂肪酸（MCT），营养丰富，香气清新。可用于烹饪、护肤、护发，一瓶多用，带来健康与自然之美。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/马来-肉骨茶香料.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '传统马来西亚风味，草本养生',
            '调料包配方正宗，烹饪简单',
            '不含防腐剂，健康美味',
            '适合搭配猪肉、鸡肉、蘑菇等',
          ],
        }
      },
    ],
  },
  {
    id: 'group8',
    title: '泰国',
    updateTime: '2025-07-19',
    tools: [
      {
        id: 1,
        name: '泰国香薰精油（Thai Aroma Essential Oil）',
        description:
          '泰国原装进口精油，萃取天然植物精华，香气纯正持久。广泛用于SPA、按摩、香薰机，舒缓压力、提升睡眠质量，让您在家也能享受泰式放松体验。',
        image: '../assets/images/泰国-香薰精油.png',
        tags: ['家庭卧室', '酒店', '送礼佳品'],
        details: {
          title: '泰国香薰精油（Thai Aroma Essential Oil）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '泰国原装进口精油，萃取天然植物精华，香气纯正持久。广泛用于SPA、按摩、香薰机，舒缓压力、提升睡眠质量，让您在家也能享受泰式放松体验。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/泰国-香薰精油.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '100%天然乳胶，安全环保',
            '回弹性好，支撑颈椎',
            '抗螨抗菌，透气舒适',
            '多尺寸可选，满足不同需求',
          ],
        }
      },
      {
        id: 2,
        name: '芒果干（Dried Mango）',
        description:
          '泰国优质芒果制作，果肉厚实，酸甜适口，保留原始果香，健康无添加，是出行零食与休闲小吃的理想选择。',
        image: '../assets/images/泰国-芒果干.png',
        tags: ['旅行零食', '下午茶', '送礼'],
        details: {
          title: '芒果干（Dried Mango）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '泰国优质芒果制作，果肉厚实，酸甜适口，保留原始果香，健康无添加，是出行零食与休闲小吃的理想选择。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/泰国-芒果干.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '选用新鲜成熟芒果，自然晒干或低温烘干',
            '不含人工色素与防腐剂',
            '富含维生素，健康美味',
            '小包装便携，随时随地享用',
          ],
        }
      },
      {
        id: 3,
        name: '天然乳胶枕（Natural Latex Pillow）',
        description:
          '精选泰国天然乳胶，柔软回弹、贴合颈部曲线，透气性强，有效缓解颈肩压力，带来舒适睡眠体验。无异味、抗螨抑菌，适合敏感肌人群，健康环保。',
        image: '../assets/images/泰国-乳胶枕.png',
        tags: ['家庭卧室', '酒店', '送礼佳品'],
        details: {
          title: '天然乳胶枕（Natural Latex Pillow）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '精选泰国天然乳胶，柔软回弹、贴合颈部曲线，透气性强，有效缓解颈肩压力，带来舒适睡眠体验。无异味、抗螨抑菌，适合敏感肌人群，健康环保。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/泰国-乳胶枕.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '100%天然乳胶，安全环保',
            '回弹性好，支撑颈椎',
            '抗螨抗菌，透气舒适',
            '多尺寸可选，满足不同需求',
          ],
        }
      },
    ],
  },
  {
    id: 'group9',
    title: '越南',
    updateTime: '2025-07-19',
    tools: [
      {
        id: 9,
        name: '越南腰果（Vietnamese Cashew Nuts）',
        description:
          '越南甄选大颗腰果，颗粒饱满，口感香脆，采用低温烘焙，锁住坚果营养与自然香气，不添加防腐剂。健康零食，补充蛋白质与不饱和脂肪酸，轻松享受健康美味。',
        image: '../assets/images/越南-腰果.png',
        tags: ['办公室零食', '运动补给', '送礼佳品'],
        details: {
          title: '越南腰果（Vietnamese Cashew Nuts）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '越南甄选大颗腰果，颗粒饱满，口感香脆，采用低温烘焙，锁住坚果营养与自然香气，不添加防腐剂。健康零食，补充蛋白质与不饱和脂肪酸，轻松享受健康美味。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/越南-腰果.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '颗粒大、饱满酥脆',
            '低温烘焙，保留营养',
            '无添加防腐剂，安全健康',
            '高蛋白，适合健身与日常零食',
          ],
        }
      },
      {
        id: 10,
        name: '越南滴漏咖啡（Vietnamese Drip Coffee）',
        description:
          '越南经典滴漏咖啡，选用优质阿拉比卡与罗布斯塔咖啡豆混合烘焙，口感浓郁，伴随焦糖与巧克力香气。搭配炼乳冲泡，轻松享受正宗越南风味。附赠滴漏壶，让冲泡更具仪式感。',
        image: '../assets/images/越南-滴漏咖啡.png',
        tags: ['早餐咖啡', '下午茶', '咖啡爱好者收藏'],
        details: {
          title: '越南滴漏咖啡（Vietnamese Drip Coffee）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '越南经典滴漏咖啡，选用优质阿拉比卡与罗布斯塔咖啡豆混合烘焙，口感浓郁，伴随焦糖与巧克力香气。搭配炼乳冲泡，轻松享受正宗越南风味。附赠滴漏壶，让冲泡更具仪式感。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/越南-滴漏咖啡.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '正宗越南风味，浓郁顺滑',
            '附赠滴漏冲泡器，操作简单',
            '适合冷热饮，多种搭配',
            '精品烘焙，香气持久',
          ],
        }
      },
      {
        id: 11,
        name: '越南手工藤编篮（Vietnamese Rattan Basket）',
        description:
          '越南传统手工藤编工艺，精选天然藤材，轻盈耐用，环保无异味。简约复古设计，适合作为收纳篮、家居装饰或野餐篮，为生活增添自然气息。',
        image: '../assets/images/越南-藤编.png',
        tags: ['家居收纳', '摄影摆拍', '户外野餐'],
        details: {
          title: '越南手工藤编篮（Vietnamese Rattan Basket）',
          date: '2025年7月1日',
          downloadLink: 'https://cubec.yz-cube.com:2025/uploads/aicbec/test.rar', // <-- 替换为产品说明书的真实链接
          mainText:
            '越南传统手工藤编工艺，精选天然藤材，轻盈耐用，环保无异味。简约复古设计，适合作为收纳篮、家居装饰或野餐篮，为生活增添自然气息。',
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/越南-藤编.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '纯手工制作，环保天然',
            '轻巧坚固，耐用易清洁',
            '多用途收纳，家居美观',
            '传统工艺与现代美学结合',
          ],
        }
      },
    ],
  },
]
