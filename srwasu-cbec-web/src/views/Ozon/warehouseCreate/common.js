export const citiesData = {
  china: [
    { shortName: "Caidian", fullName: "Caidian, Hubei Sheng, China" },
    { shortName: "Cangzhou", fullName: "Cangzhou, Hebei Sheng, China" },
    { shortName: "Changji", fullName: "Changji, Xinjiang Uyghur Autonomous Region, China" },
    { shortName: "Changji Huizu Zizhizhou", fullName: "Changji Huizu Zizhizhou, Xinjiang Uyghur Autonomous Region, China" },
    { shortName: "Changleng", fullName: "Changleng, Jiangxi Sheng, China" },
    { shortName: "Changling", fullName: "Changling, Jilin Sheng, China" },
    { shortName: "Changping", fullName: "Changping, Beijing, China" },
    { shortName: "Changqing", fullName: "Changqing, Shandong Sheng, China" },
    { shortName: "Changsha", fullName: "Changsha, Changsha, Hunan Sheng, China" },
    { shortName: "Changsha", fullName: "Changsha, Hunan Sheng, China" },

    { shortName: "Xiamen", fullName: "Xiamen, Fujian Sheng, China" },
    { shortName: "Xiangtan", fullName: "Xiangtan, Hunan Sheng, China" },
    { shortName: "Xianyang", fullName: "Xianyang, Shaanxi, China" },
    { shortName: "Xiazhuang", fullName: "Xiazhuang, Weihai, Shandong Sheng, China" },
    { shortName: "Xifeng", fullName: "Xifeng, Liaoning Sheng, China" },
    { shortName: "Xilin Hot", fullName: "Xilin Hot, Xilingol League, Inner Mongolia Autonomous Region, China" },
    { shortName: "Xingcheng", fullName: "Xingcheng, Liaoning Sheng, China" },
    { shortName: "Xinji", fullName: "Xinji, Hebei Sheng, China" },
    { shortName: "Xinqing", fullName: "Xinqing, Heilongjiang Sheng, China" },
    { shortName: "Xinxiang", fullName: "Xinxiang, Xinxiang, Henan Sheng, China" },

    { shortName: "Shenzhen", fullName: "Shenzhen, Guangdong Sheng, China" },
    { shortName: "Shenyang", fullName: "Shenyang, Shenyang, Liaoning Sheng, China" },
    { shortName: "Shenyang", fullName: "Shenyang, Liaoning Sheng, China" },
    { shortName: "Shaping", fullName: "Shaping, Guangdong Sheng, China" },

    { shortName: "Hangzhou", fullName: "Hangzhou, Zhejiang Sheng, China" },
    { shortName: "Hancheng", fullName: "Hancheng, Shaanxi, China" },
    { shortName: "Hancheng", fullName: "Hancheng, Henan Sheng, China" },
    { shortName: "Hanchuan", fullName: "Hanchuan, Hubei Sheng, China" },
    { shortName: "Handan", fullName: "Handan, Hebei Sheng, China" },
    { shortName: "Hanting", fullName: "Hanting, Shandong Sheng, China" },
    { shortName: "Hanzhong", fullName: "Hanzhong, Shaanxi, China" },
    { shortName: "Hengshui", fullName: "Hengshui, Hebei Sheng, China" },
    { shortName: "Hengyang", fullName: "Hengyang, Hunan Sheng, China" },

    { shortName: "Tianjin", fullName: "Tianjin, China" },
    { shortName: "Tianshui", fullName: "Tianshui, Gansu Sheng, China" },
    { shortName: "Tangjiazhuang", fullName: "Tangjiazhuang, Hebei Sheng, China" },
    { shortName: "Tangshan", fullName: "Tangshan, Hebei Sheng, China" },

    { shortName: "Guangzhou", fullName: "Guangzhou, Guangdong Sheng, China" },
    { shortName: "Guang'an", fullName: "Guang'an, Sichuan Sheng, China" },
    { shortName: "Guangming", fullName: "Guangming, Jilin Sheng, China" },
    { shortName: "Guangshui", fullName: "Guangshui, Hubei Sheng, China" },
    { shortName: "Guangyuan", fullName: "Guangyuan, Sichuan Sheng, China" },
    { shortName: "Guankou", fullName: "Guankou, Hunan Sheng, China" }


  ]
};

export const searchCity = (country, query) => {
  // 检查 citiesData 是否存在并是一个对象
  if (!citiesData || typeof citiesData !== 'object') {
    return [];
  }

  // 检查 country 是否为有效字符串
  if (typeof country !== 'string' || country.trim() === '') {
    return [];
  }

  // 将国家名称转换为小写并移除多余空格
  const normalizedCountry = country.trim().toLowerCase();

  // 检查指定的国家是否存在
  if (!citiesData[normalizedCountry]) {
    return [];
  }

  // 检查 query 是否为有效字符串，移除前后空格
  const trimmedQuery = query.trim();
  if (typeof trimmedQuery !== 'string' || trimmedQuery === '') {
    return [];
  }

  // 执行过滤，忽略大小写和空格
  return citiesData[normalizedCountry].filter(city =>
    city.shortName.toLowerCase().includes(trimmedQuery.toLowerCase())
  );
};

