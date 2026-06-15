# شرح التسليم بالعربي

## ماذا يحتوي المشروع؟

هذا المشروع يحل Assignment 2: YouTube Video Search App.

التطبيق يحتوي على:

- خانة إدخال للبحث في YouTube.
- زر Search.
- اتصال بـ YouTube API باستخدام Retrofit.
- عرض النتائج داخل RecyclerView.
- عرض العنوان، الوصف، وقت النشر، اسم القناة، والصورة المصغرة.
- تحميل الصور باستخدام Glide.
- ProgressBar أثناء التحميل.
- رسائل خطأ عند الإدخال الفارغ، مشكلة الإنترنت، عدم وجود نتائج، أو مشكلة API.
- ميزة اختيارية للـ extra credit:
  - ترتيب النتائج حسب relevance أو upload date أو view count أو rating.
  - فلترة النتائج حسب مدة الفيديو: any أو short أو medium أو long.
  - عند اختيار view count، التطبيق يجلب عدد المشاهدات ويرتب النتائج حسبها.

## خطوات التشغيل

1. افتح مجلد `YouTubeVideoSearchApp` في Android Studio.
2. انتظر Gradle Sync.
3. شغل التطبيق على Emulator أو جهاز Android.
4. اكتب كلمة بحث مثل:

```text
android tutorial
```

5. اضغط Search.

## ماذا تقول في فيديو التسليم؟

يمكنك تسجيل فيديو 3-5 دقائق بهذا الترتيب:

1. افتح التطبيق واذكر أنه تطبيق بحث فيديوهات YouTube.
2. اكتب كلمة بحث واضغط Search.
3. غيّر خيار الترتيب أو مدة الفيديو ثم اضغط Search مرة ثانية.
4. وضح ظهور ProgressBar أثناء التحميل.
5. اعرض النتائج ومرر داخل RecyclerView.
6. اشرح أن كل نتيجة تعرض:
   - Video Title
   - Description
   - Publish Time
   - Channel Title
   - Thumbnail Image
7. امسح النص واضغط Search لإظهار رسالة الإدخال الفارغ.
8. اختم بأن المشروع يستخدم Retrofit للشبكة وGlide للصور.

## GitHub

ارفع مجلد المشروع إلى GitHub كمستودع عام، وتأكد من وجود ملف `README.md`.
