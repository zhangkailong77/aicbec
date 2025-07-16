// 注意：我们现在导出的不再是 tools，而是 toolGroups
export const toolGroups = [
  {
    id: 'group1',
    title: '图片视频创作',
    updateTime: '2025-07-07 13:40:36',
    tools: [
      { id: 1, name: '即梦AI', description: '今日新品：利用 VEO3 AI 技术快速生成专业的 A...', image: '../assets/images/即梦AI.png', tags: ['ASMR', '视频生成'], link: 'https://jimeng.jianying.com/' },
      { id: 2, name: '通义万相', description: '今日新品：Kuse AI是一款全能AI画布，您可以将...', image: '../assets/images/通义万相.png', tags: ['人工智能', '数据处理'], link: 'https://www.tongyi.com/qianwen/' },
      { id: 3, name: '可灵AI', description: '今日新品：Pixfy AI 是一款多合一 AI 图像编辑器...', image: '../assets/images/可灵AI.png', tags: ['照片编辑', 'AI工具'], link: 'https://app.klingai.com/cn/' },
      { id: 4, name: '文心一格', description: '今日新品：在线AI网页翻译工具，支持多种语言...', image: '../assets/images/文心一格.png', tags: ['翻译', 'AI'], link: 'https://yige.baidu.com/'},
      { id: 5, name: 'DALL·E', description: '今日新品：Parsewise 从复杂文档中提取、验证...', image: '../assets/images/DALL·E.png', tags: ['文档处理', '效率'], link: 'https://openai.com/index/dall-e-3/' },
      { id: 6, name: 'Midjourney', description: '今日新品：利用 AI 技术生成名人声音和视频的工...', image: '../assets/images/Midjourney.png', tags: ['音频生成', '有趣'], link: 'https://www.midjourney.com/imagine' },
      { id: 7, name: '美图AI', description: '今日新品：AI分析孩子独特才能的发现平台，提...', image: '../assets/images/美图AI.png', tags: ['教育', '分析'], link: 'https://www.designkit.com/' },
      { id: 8, name: 'Comfyui', description: '今日新品：Filtrix AI 是一款简单的 AI 图片编辑器...', image: '../assets/images/Comfyui.png', tags: ['图片编辑', '设计'], link: 'https://www.comfy.org/zh-cn/' }
    ]
  },
  {
    id: 'group2',
    title: '大语言模型',
    updateTime: '2025-07-06 18:00:00',
    tools: [
      // 为了演示，我们用同样的图片，但可以想象它们是不同的工具
      { id: 9, name: 'deepseek', description: '热门推荐：这是一个非常受欢迎的工具...', image: '../assets/images/deepseek.png', tags: ['热门', '推荐'], link: 'https://www.deepseek.com/' },
      { id: 10, name: '通义千问', description: '热门推荐：很多人都在用这个...', image: '../assets/images/通义千问.png', tags: ['效率', '流行'], link: 'https://www.tongyi.com/qianwen/' },
      { id: 11, name: '文心一言', description: '热门推荐：帮你解决一个大问题...', image: '../assets/images/文心一言.png', tags: ['AI', '创造'], link: 'https://yiyan.baidu.com/' },
      { id: 12, name: '豆包', description: '热门推荐：简单易用，功能强大...', image: '../assets/images/豆包.png', tags: ['视频', '音频'], link: 'https://www.doubao.com/chat/' },
      { id: 13, name: '讯飞星火', description: '热门推荐：另一个非常受欢迎的工具...', image: '../assets/images/讯飞星火.png', tags: ['有趣', '推荐'], link: 'https://xinghuo.xfyun.cn/' },
      { id: 14, name: '智谱清言', description: '热门推荐：第六个很多人都在用这个...', image: '../assets/images/智谱清言.png', tags: ['文档', '流行'], link: 'https://chatglm.cn/main/alltoolsdetail?lang=zh' },
      { id: 15, name: 'ChatGPT', description: '热门推荐：第七个帮你解决一个大问题...', image: '../assets/images/ChatGPT.png', tags: ['教育', '分析'], link: 'https://chatgpt.com/' },
      { id: 16, name: 'Gemini', description: '热门推荐：第八个简单易用，功能强大...', image: '../assets/images/Gemini.png', tags: ['翻译', 'AI'], link: 'https://gemini.google.com/app' }
    ]
  },
  {
    id: 'group3',
    title: '综合分类',
    updateTime: '2025-07-05 09:12:00',
    tools: [
       // 再次复制，但ID和描述不同
      { id: 17, name: '蝉妈妈', description: '本周精选：不容错过的第一款工具...', image: '../assets/images/蝉妈妈ai.png', tags: ['精选', '高效'], link: 'https://tools.chanmama.com/' },
      { id: 18, name: '火山引擎', description: '本周精选：编辑们一致推荐...', image: '../assets/images/火山引擎.png', tags: ['编辑推荐', '设计'], link: 'https://www.volcengine.com/' },
      { id: 19, name: '魔音工坊', description: '本周精选：不容错过的第三款工具...', image: '../assets/images/魔音工坊.png', tags: ['精选', '高效'], link: 'https://www.moyin.com/' },
      { id: 20, name: '天工Skywork', description: '本周精选：第四款编辑们一致推荐...', image: '../assets/images/天工Skywork.png', tags: ['编辑推荐', '设计'], link: 'https://www.tiangong.cn/' },
      { id: 21, name: 'Minimax', description: '本周精选：第五款不容错过的工具...', image: '../assets/images/Minimax.png', tags: ['精选', '高效'], link: 'https://www.minimaxi.com/' },
      { id: 22, name: 'Runway', description: '本周精选：第六款编辑们一致推荐...', image: '../assets/images/Runway.png', tags: ['编辑推荐', '设计'], link: 'https://runwayml.com/' },
      { id: 23, name: 'latent sync', description: '本周精选：第七款不容错过的工具...', image: '../assets/images/latent sync.png', tags: ['精选', '高效'], link: 'https://www.latentsync.org/' },
      { id: 24, name: 'Heygen', description: '本周精选：第八款编辑们一致推荐...', image: '../assets/images/Heygen.png', tags: ['编辑推荐', '设计'], link: 'https://www.heygen.com/' }
    ]
  }
]