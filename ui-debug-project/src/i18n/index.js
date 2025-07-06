// src/i18n/index.js
import { createI18n } from 'vue-i18n'
// 导入所有语言文件
import zh from '../locales/zh.json'
import en from '../locales/en.json'
import ja from '../locales/ja.json'
import es from '../locales/es.json'
import ko from '../locales/ko.json'
import fr from '../locales/fr.json'
import de from '../locales/de.json'
import ru from '../locales/ru.json'
import pt from '../locales/pt.json'
import ar from '../locales/ar.json'
import hi from '../locales/hi.json'
import th from '../locales/th.json'
import vi from '../locales/vi.json'
import ms from '../locales/ms.json'
import id from '../locales/id.json'

const i18n = createI18n({
  legacy: false,
  locale: 'zh',
  fallbackLocale: 'en',
  messages: {
    // 注册所有语言
    zh, en, ja, es, ko, fr, de, ru, pt, ar, hi, th, vi, ms, id
  }
})

export default i18n