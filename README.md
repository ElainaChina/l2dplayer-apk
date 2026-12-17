# Live2D 播放器（Android 壳）

把 [danborutori/live2dPlayer](https://github.com/danborutori/live2dPlayer)（MIT）那个单页播放器包成 APK。

- 原页面依赖的 5 个 CDN 脚本已全部换成本地文件，断网可用。
- 页面由假域名 `http://l2d.local` 供流，origin 是正常 http，避免 `file://` 的各种限制。
- 支持点「选择 ZIP」导入模型（WebView 文件选择器）、原页面的全屏按钮、双指缩放旋转。

## 原项目能力

拖放 / 选择 ZIP 或文件夹；单指平移、双指缩放与旋转；点击部件触发动作；按参数阈值播放 Sound/ 里的音频；眨眼与视线跟随。
