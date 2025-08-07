# Library-Management-System-Android-App-Kotlin
### Library Management App



1\. Bu uygulama bir kütüphane yönetim sisteminin Android-Kotlin Frontend tarafını temsil etmektedir.

&nbsp;  Öğrenciler kayıt olabilir, giriş yapabilir, kitapları görüntüleyebilir ve kitap ödünç alabilirler.



2\. Uygulama bir ASP.NET Core Web API projesine bağlı olarak çalışmaktadır.





#### 

#### &nbsp;Özellikler

* Kullanıcı Kaydı ve Giriş Sistemi  
* Kitapları Listeleme  
* Kitap Ödünç Alma  
* Öğrencinin Aldığı Kitapları Görüntüleme  
* Kütüphane ID'ye Göre Kitap Listeleme  
* Profil Sayfası (Ad Soyad, Email)  
* API ile Gerçek Zamanlı İletişim (Retrofit2)  
* ViewBinding, RecyclerView, SharedPreferences  





#### Proje Yapısı

com.example.libary/

&nbsp;	├── adapter/                         → RecyclerView adaptörleri

&nbsp;	├── api/                             → Retrofit arayüzleri ve yapılandırması

&nbsp;	├── model/                           → Veri modelleri (Book, Student, vb.)

&nbsp;	├── LoginActivity.kt                 → Giriş ekranı

&nbsp;	├── RegisterActivity.kt              → Kayıt ekranı

&nbsp;	├── MainActivity.kt                  → Ana menü ekranı

&nbsp;	├── BookListActivity.kt              → Tüm kitaplar

&nbsp;	├── StudentBookActivity.kt           → Kitap alma formu

&nbsp;	├── StudentBooksReportActivity.kt    → Aldığı kitaplar

&nbsp;	├── LibraryBooksReportActivity.kt    → Kütüphane kitap raporu

&nbsp;	└── ProfileActivity.kt               → Kullanıcı profili







#### Kurulum



1\. Projeyi indir.

2\. Android Studio'yu aç ve `Open` seçeneği ile proje klasörünü seç.

3\. `AndroidManifest.xml` dosyasına aşağıdaki satırı ekle:

&nbsp;  <uses-permission android:name="android.permission.INTERNET" />

4\. API IP adresini `ApiUtil.kt` içinden kendi backend IP’nize göre güncelle.

5\. Projeyi çalıştır.











#### &nbsp;Test Adımları



1\. Uygulamayı çalıştırın.

2\. Kayıt ekranından yeni kullanıcı oluşturun.

3\. Giriş yaptıktan sonra ana menüden:

* &nbsp;   Kitapları listeleyin
* &nbsp;   Kitap alın
* &nbsp;   Aldığınız kitapları görüntüleyin
* &nbsp;   Kütüphane ID girerek kitapları listeleyin
* &nbsp;   Profil bilgilerinize göz atın









#### Notlar



* &nbsp;ViewBinding ile tüm XML öğeleri yönetilmektedir.  
* &nbsp;Kullanıcı oturumu SharedPreferences ile tutulur.  
* &nbsp;API ile tüm işlemler Retrofit aracılığıyla gerçekleştirilir.  
* &nbsp;JSON dönüşümleri için GSON kullanılmıştır.  
* &nbsp;Uygulama, ayrı bir ASP.NET Core Web API projesine bağlı olarak çalışmaktadır.  





#### Geliştirici Notu



&nbsp;	Bu dosya yalnızca Android frontend için hazırlanmıştır. Backend (ASP.NET Core Web API) ayrı bir repodadır.





















































