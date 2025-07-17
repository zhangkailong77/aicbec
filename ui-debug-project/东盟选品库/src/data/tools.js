// 注意：我们现在导出的不再是 tools，而是 toolGroups
export const toolGroups = [
  {
    id: 'group0',
    title: '大赛支持',
    updateTime: '2025-07-07 20:40:36',
    tools: [
      {
        id: 1,
        name: '颜值蓝音（YANZ SHOKZ）OpenRun Pro S810骨传导开放式蓝牙耳机',
        description: '骨传导开放式蓝牙耳机',
        image: '../assets/images/03牛仔蓝.png',
        tags: ['数码产品', '耳机'],
        details: {
          title: 'OpenRun Pro S810：革命性听音体验，为运动而声',
          date: '产品亮点更新于 2025年7月1日',
          downloadLink: 'https://example.com/downloads/OpenRun_Pro_S810_Manual.pdf', // <-- 替换为产品说明书的真实链接
          mainText:
            '探索OpenRun Pro S810，这款旗舰级骨传导运动耳机专为追求极致音质与舒适佩戴的你而设计。采用创新的开放式聆听方案，它在保证高品质音乐享受的同时，让你能时刻感知周围环境音，无论是户外跑步、骑行还是日常通勤，都能确保安全。',
          // 原 trainingTime 字段已修改为 featuresTitle 以适应产品描述
          featuresTitle: '核心功能亮点', 
          image: '../assets/images/modals/headphone-details.png', // 这是弹窗内部显示的图片，请确保路径正确
          // 原 trainingItems 数组已修改为产品特性列表
          trainingItems: [
            'Shokz TurboPitch™ 技术：搭载第九代骨传导技术，带来清澈中高音与深沉有力的低音。',
            '开放式设计：不入耳，不堵塞耳道，佩戴舒适，同时保障运动安全。',
            '10小时续航与快充：支持长达10小时的音乐与通话，充电5分钟即可使用1.5小时。',
            'IP55级防水防汗：无惧汗水和雨水侵袭，让您在各种天气下都能尽情运动。',
            '双重降噪通话：配备双硅麦克风，即使在嘈杂环境也能保持通话清晰。',
          ],
        }
      },
      {
        id: 2,
        name: '极睿科技',
        description:
          '北京极睿科技有限责任公司成立于2017年，致力于打造中国领先的全链路电商内容生成引擎',
        image: '../assets/images/极睿科技.png',
        tags: ['AI绘图', 'AI短视频'],
        details: {
          title: '2025面向RCEP"AI+跨境电商"创新应用大赛赛前培训安排',
          date: '2025年6月1日',
          mainText:
            '为帮助参赛选手更好地准备比赛，大赛组委会将于下周举办一系列线上培训活动。具体安排如下：',
          trainingTime: '2025年6月8日至6月12日，每天晚上19:00-21:00',
          image: '../assets/images/modals/cat-image.png', // 这是弹窗内部显示的图片，请确保路径正确
          trainingItems: [
            '6月8日: AI技术在跨境电商中的应用概述',
            '6月9日: 自然语言处理在跨境电商中的应用',
            '6月10日: 计算机视觉在跨境电商中的应用',
            '6月11日: 推荐系统在跨境电商中的应用',
            '6月12日: 项目展示与答疑技巧',
          ],
        },
      },
      {
        id: 3,
        name: '容智信息',
        description:
          '容智信息致力于为企业提供人工智能数字生产力（AI Workforce）和具备国际标准的数智化行业解决方案',
        image: '../assets/images/容智信息.png',
        tags: ['Agent', '数字人'],
        link: 'https://www.infodator.com/',
      },
    ],
  },
  {
    id: 'group1',
    title: '图片视频创作',
    updateTime: '2025-07-07 13:40:36',
    tools: [
      {
        id: 1,
        name: '即梦AI',
        description:
          '即梦AI 是一款支持文字转视频、图像生成的视频创作工具，基于最新的Veo或Sora类技术，适合短视频、AI广告、创意展示等场景',
        image: '../assets/images/即梦AI.png',
        tags: ['图像生成', '视频生成'],
        link: 'https://jimeng.jianying.com/',
      },
      {
        id: 2,
        name: '通义万相',
        description:
          '阿里出品的图像生成平台，支持文生图、图生图、商品图优化等功能，广泛应用于电商设计、营销图生成',
        image: '../assets/images/通义万相.png',
        tags: ['AI绘图', '图像编辑'],
        link: 'https://www.tongyi.com/qianwen/',
      },
      {
        id: 3,
        name: '可灵AI',
        description:
          '可灵AI 是快手推出的新一代AI创意生产力平台，基于快手自研大模型可灵和可图，提供高质量视频及图像生成能力',
        image: '../assets/images/可灵AI.png',
        tags: ['图像编辑', '商品图设计'],
        link: 'https://app.klingai.com/cn/',
      },
      {
        id: 4,
        name: '文心一格',
        description:
          '百度旗下的AI绘画平台，依托文心大模型支持多种绘画风格的图像生成，适合创意插画、视觉设计等领域。',
        image: '../assets/images/文心一格.png',
        tags: ['文生图', '多风格绘画'],
        link: 'https://yige.baidu.com/',
      },
      {
        id: 5,
        name: 'DALL·E',
        description:
          '由 OpenAI 推出的强大图像生成模型，支持文字生成图像、局部涂抹重绘、图像扩展等功能，现已整合入 ChatGPT',
        image: '../assets/images/DALL·E.png',
        tags: ['图像生成', '图像编辑'],
        link: 'https://openai.com/index/dall-e-3/',
      },
      {
        id: 6,
        name: 'Midjourney',
        description:
          '专注高品质美术插画生成的AI工具，广受设计师与创意人欢迎，生成风格丰富，适合封面设计、角色概念等',
        image: '../assets/images/Midjourney.png',
        tags: ['高质量图像', '艺术风格'],
        link: 'https://www.midjourney.com/imagine',
      },
      {
        id: 7,
        name: '美图AI',
        description:
          '美图公司推出的AI能力平台，提供美颜、图像识别、背景处理等API，广泛应用于美图秀秀、美拍等产品与B端合作场景',
        image: '../assets/images/美图AI.png',
        tags: ['图像智能', '美颜修图'],
        link: 'https://www.designkit.com/',
      },
      {
        id: 8,
        name: 'Comfyui',
        description:
          '一款基于 Stable Diffusion 的开源图像生成工具，界面采用节点式流程设计，适合深度定制图像生成流程，广泛用于 AI 插画和模型调试',
        image: '../assets/images/Comfyui.png',
        tags: ['可视化工作流', '图像生成'],
        link: 'https://www.comfy.org/zh-cn/',
      },
    ],
  },
  {
    id: 'group2',
    title: '大语言模型',
    updateTime: '2025-07-06 18:00:00',
    tools: [
      {
        id: 9,
        name: 'deepseek',
        description:
          'DeepSeek是一款专注于代码生成与智能问答的国产大模型工具，强化中英文代码生成、复杂推理、多轮对话，支持API调用与模型开源部署',
        image: '../assets/images/deepseek.png',
        tags: ['推理增强', '开源模型'],
        link: 'https://www.deepseek.com/',
      },
      {
        id: 10,
        name: '通义千问',
        description:
          '由阿里云推出的通用大语言模型，支持文本创作、代码生成、逻辑问答、知识总结等能力，兼容企业级API接入',
        image: '../assets/images/通义千问.png',
        tags: ['阿里出品', '效率提升'],
        link: 'https://www.tongyi.com/qianwen/',
      },
      {
        id: 11,
        name: '文心一言',
        description:
          '百度推出的多模态大模型，支持写作、逻辑问答、图文生成，已广泛用于搜索、办公、教育等场景，擅长中文语义理解',
        image: '../assets/images/文心一言.png',
        tags: ['AI创作', '中文优化'],
        link: 'https://yiyan.baidu.com/',
      },
      {
        id: 12,
        name: '豆包',
        description:
          '字节跳动推出的大模型助手，定位简洁高效，具备文案生成、PPT制作、语义识别等功能，适合日常工作与AI内容创作',
        image: '../assets/images/豆包.png',
        tags: ['轻量对话', '效率办公'],
        link: 'https://www.doubao.com/chat/',
      },
      {
        id: 13,
        name: '讯飞星火',
        description:
          '讯飞星火是科大讯飞推出的大模型平台，具备优秀的语音识别、语义理解和内容生成能力，广泛应用于教学辅导、办公助理、智能客服等场景',
        image: '../assets/images/讯飞星火.png',
        tags: ['语音识别强', '教育优势'],
        link: 'https://xinghuo.xfyun.cn/',
      },
      {
        id: 14,
        name: '智谱清言',
        description:
          '由智谱AI与清华大学联合研发，基于GLM架构，支持多轮对话、代码生成、文案撰写，中文理解力强，适合教育科研与行业部署',
        image: '../assets/images/智谱清言.png',
        tags: ['清华智谱', '知识问答'],
        link: 'https://chatglm.cn/main/alltoolsdetail?lang=zh',
      },
      {
        id: 15,
        name: 'ChatGPT',
        description:
          '由OpenAI推出的ChatGPT基于GPT-4模型，支持强大的文本生成、语言理解、代码能力及插件扩展，广泛应用于教育、办公、开发等领域',
        image: '../assets/images/ChatGPT.png',
        tags: ['OpenAI', '英文强'],
        link: 'https://chatgpt.com/',
      },
      {
        id: 16,
        name: 'Gemini',
        description:
          'Gemini是谷歌推出的多模态大模型，结合搜索引擎能力与图文理解优势，适用于内容生成、信息检索、逻辑问答和网页处理等任务',
        image: '../assets/images/Gemini.png',
        tags: ['多模态理解', '搜索整合'],
        link: 'https://gemini.google.com/app',
      },
    ],
  },
  {
    id: 'group3',
    title: '综合分类',
    updateTime: '2025-07-05 09:12:00',
    tools: [
      {
        id: 17,
        name: '蝉妈妈',
        description:
          '蝉妈妈是一站式短视频与直播电商数据分析平台，支持抖音、小红书、快手等平台达人、商品、直播数据追踪，广泛用于选品决策与营销投放分析',
        image: '../assets/images/蝉妈妈ai.png',
        tags: ['数据分析', '短视频电商'],
        link: 'https://tools.chanmama.com/',
      },
      {
        id: 18,
        name: '火山引擎',
        description:
          '火山引擎是字节跳动推出的云计算与AI一体化服务平台，提供智能语音、图像识别、大模型能力等产品，广泛应用于智能客服、内容审核、推荐系统等场景',
        image: '../assets/images/火山引擎.png',
        tags: ['企业级AI平台', '智能服务'],
        link: 'https://www.volcengine.com/',
      },
      {
        id: 19,
        name: '魔音工坊',
        description:
          '魔音工坊是一款支持多语言、多角色的AI语音合成平台，提供高质量音频生成服务，广泛应用于短视频配音、教育内容朗读、智能播报等场景',
        image: '../assets/images/魔音工坊.png',
        tags: ['AI配音', '多语种语音合成'],
        link: 'https://www.moyin.com/',
      },
      {
        id: 20,
        name: '天工Skywork',
        description:
          '天工Skywork由昆仑万维推出，具备文本生成、对话问答、逻辑推理等通用能力，已在搜索引擎、浏览器、办公等多个场景中落地应用',
        image: '../assets/images/天工Skywork.png',
        tags: ['通用能力', '多场景应用'],
        link: 'https://www.tiangong.cn/',
      },
      {
        id: 21,
        name: 'Minimax',
        description:
          'MiniMax是一家专注于多模态生成式AI的企业，推出ABAB大模型，支持文本、语音、图像等多种输入输出形式，具备出色的中文语义理解与生成能力',
        image: '../assets/images/Minimax.png',
        tags: ['生成式AI', '多模态支持'],
        link: 'https://www.minimaxi.com/',
      },
      {
        id: 22,
        name: 'Runway',
        description:
          'Runway是面向创意工作者的AI视频生成平台，支持文本转视频、图像动画生成、视频编辑等功能，常用于影视制作、广告创意与AI视觉创作',
        image: '../assets/images/Runway.png',
        tags: ['AI视频生成', '创意制作'],
        link: 'https://runwayml.com/',
      },
      {
        id: 23,
        name: 'latent sync',
        description:
          'LatentSync是一款AI口型同步工具，可将任意语言配音与原视频人物口型匹配，支持多语言同步输出，适用于短视频出海、本地化翻译与AI生成内容',
        image: '../assets/images/latent sync.png',
        tags: ['AI口型同步', '多语言视频'],
        link: 'https://www.latentsync.org/',
      },
      {
        id: 24,
        name: 'Heygen',
        description:
          'HeyGen是一款全球领先的AI数字人视频生成平台，用户可通过文本快速生成带语音和数字人的视频内容，广泛应用于电商介绍、培训、企业宣传等领域',
        image: '../assets/images/Heygen.png',
        tags: ['数字人生成', '视频播报'],
        link: 'https://www.heygen.com/',
      },
    ],
  },
]
