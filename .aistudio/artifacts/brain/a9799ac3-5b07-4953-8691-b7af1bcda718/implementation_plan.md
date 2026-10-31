# Mola Başlatma Akışı ve Ana Ekran Widget'ı Uygulama Planı

Kullanıcının mola ekranına girdiğinde ne yapacağını rahatça anlayabilmesi için sayacın hemen başlamayıp hazırlık sonrasında kullanıcı "Başlat" butonuna basınca başlaması ve telefonun ana ekranına eklenebilir pratik bir göz sağlığı widget'ının eklenmesi planlanmıştır.

---

## 1. Mola Ekranı Hazırlık Aşaması (`AnimatedExerciseScreen.kt`)
- **Mevcut Durum:** Mola ekranı açıldığı ilk saniyeden itibaren 20 saniye geri saymaya başlıyordu. Bu durum kullanıcının ne yapacağını okuyup hazırlanmasına fırsat vermeden sürenin tükenmesine yol açıyordu.
- **Yapılacak Düzenleme:**
  - Sayacın başlangıç durumu duraklatılmış (`isRunning = false`) olacak.
  - Ekranda önce büyük ve net bir hazırlık yönergesi gösterilecek:
    - **Başlık:** "6 Metre Uzağa Bakın"
    - **Açıklama:** "Telefonu hafifçe indirin. Pencereden dışarı veya odanın en uzak noktasına odaklanın. Hazır olduğunuzda Molayı Başlat butonuna dokunun."
  - Ortadaki sayaç dairesinde "20 saniye" sabit bekleyecek.
  - Sayacın hemen altında büyük, vurgulu bir **"Molayı Başlat"** butonu yer alacak.
  - Butona basıldığı an 20 saniyelik sayaç başlayacak, süre bittiğinde telefon titreyecek ve "Tamamla" butonu aktifleşecek.
  - Kullanıcı önceden uzağa baktıysa süreyi beklemeden doğrudan basabileceği "Uzağa Baktım / Tamamla" butonu korunacak.

---

## 2. Ana Ekrana Eklenebilir Mola Sayacı Widget'ı
- **Amaç:** Uygulamayı açmaya gerek kalmadan, telefonun ana ekranından sonraki molaya kaç dakika kaldığını ve bugünkü mola durumunu tek bakışta görebilmek.
- **Bileşenler:**
  - `EyeCareWidgetProvider`: Android standart `AppWidgetProvider` yapısı.
  - `res/layout/widget_eye_care.xml`: Sade, Material 3 tasarım diline uygun kompakt widget görünümü (kalan mola süresi, göz ikonu, bugün yapılan mola sayısı).
  - `res/xml/eye_care_widget_info.xml`: Widget boyutlandırma ve önizleme tanımları.
  - `AndroidManifest.xml` içine widget alıcısının (`receiver`) kaydedilmesi.
  - Servis ve zamanlayıcı her güncellendiğinde widget'ın anlık süreyi yansıtacak şekilde güncellenmesi.

---

## 3. Doğrulama ve Derleme
- `compile_applet` ile tüm kodların hatasız derlendiğinin doğrulanması.
- En güncel APK'nın `apk/20-20-20-Goz-Sagligi.apk` dosyasına derlenerek kuruluma hazır hale getirilmesi.
