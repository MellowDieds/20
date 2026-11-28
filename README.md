# 🌿 20-20-20 Göz Sağlığı Mola Hatırlatıcısı (Android)

---

<div align="center">

## 📲 UYGULAMAYI TELEFONUNUZA İNDİRİN

En güncel, test edilmiş ve imzalanmış Android APK dosyasını tek tıkla telefonunuza indirmek için aşağıdaki butona dokunun:

<br />

# [👉 📥 20-20-20-Goz-Sagligi.apk DOSYASINI İNDİR (23 MB) 👈](https://github.com/MellowDieds/20/raw/main/apk/20-20-20-Goz-Sagligi.apk)

<br />

[![Hemen İndir](https://img.shields.io/badge/📲_HEMEN_İNDİR-Android_APK_(Direkt_İndir)-2ea44f?style=for-the-badge&logo=android&logoColor=white)](https://github.com/MellowDieds/20/raw/main/apk/20-20-20-Goz-Sagligi.apk)

<br />

> ⚡ **Telefondan Tek Tıkla Kurulum:**
> 1. Yukarıdaki yeşil **"HEMEN İNDİR"** butonuna dokunun.
> 2. APK dosyası telefonunuza hemen inmeye başlayacaktır.
> 3. İndirme bittiğinde bildirime dokunup **"Yükle"** butonuna basın.
> *(Telefonunuz "Bilinmeyen kaynaklardan yükleme" uyarısı verirse izin verin).*

</div>

---

Ekran kullanımına bağlı dijital göz yorgunluğunu (**Computer Vision Syndrome - CVS**) ve göz kuruluğunu azaltmak için geliştirilmiş, **20-20-20 kuralını** nazikçe hatırlatan ve **klinik göz dinlendirme egzersizleri** sunan modern Android uygulaması.

---

## 📱 Basit, Etkili ve Bilimsel: 20-20-20 Kuralı

Ekran başında gereksiz ve uygulanamaz hareketler yerine doğrudan göz doktorlarının (AAO) altın standardı:

1. **🔭 6 Metre Uzağa Odaklanma:**
   - Ekrana bakarken kramp giren göz odak kasları (siliyer kaslar) yalnızca **en az 6 metre (20 feet)** uzağa bakıldığında tamamen gevşer.
   - **Hazırlık & Kontrol Sizde:** Mola ekranı açıldığında süre hemen tükenmez. Kullanıcı yönergeyi okur, telefonu indirip gözlerini uzağa odaklar ve **"Molayı Başlat"** butonuna basar.
   - **Titreşimli Geri Bildirim:** 20 saniye dolduğunda telefon titrer; süre boyunca ekrana bakmak zorunda kalmazsınız.

2. **📲 Ana Ekran Mola Sayacı Widget'ı:**
   - Uygulamayı açmaya gerek kalmadan telefonun ana ekranından sonraki molaya kaç dakika kaldığını görün.
   - Tek dokunuşla ana ekrandan molayı başlatın.

---

## ⚡ Diğer Özellikler

- **Akıllı Ekran Takibi (Foreground Service):** Ekran açıkken aktif süreyi sayar, kapandığında otomatik duraklar.
- **Sıfır Rahatsızlık İlkesi:** Sayım süresince kullanıcıyı gereksiz yere bölmez.
- **Nazik Üst Bildirim:** 20 dakika dolduğunda ekranın üstünde zarif erteleme ve mola seçeneği sunar.
- **İstatistik & Kayıt (Room Veritabanı):** Günlük mola sayısı, toplam aktif ekran süresi ve göz rahatlama takibi.

---

## 📲 Doğrudan APK İndir & Kur (Telefonunuzdan)

GitHub deponuzdan telefonunuza hemen kurmak için iki kolay yol hazırladık:

### 1. Yol: Doğrudan Depodan APK İndirme
Depodaki hazır **[`apk/20-20-20-Goz-Sagligi.apk`](apk/20-20-20-Goz-Sagligi.apk)** dosyasına tıklayıp **Download** butonuna basarak doğrudan telefonunuza indirebilir ve hemen yükleyebilirsiniz.

### 2. Yol: Otomatik GitHub Releases (Assets)
Projeye eklenen `.github/workflows/build-apk.yml` iş akışı sayesinde yeni bir **Release** yayınladığınızda (veya **Actions** sekmesinden *"Run workflow"* çalıştırdığınızda) güncel `20-20-20-Goz-Sagligi.apk` dosyası sürüm notlarınızı koruyarak otomatik olarak **Assets** bölümüne eklenir.

---

## 🔬 Bilimsel ve Tıbbi Dayanak

Uygulama, **Amerikan Oftalmoloji Akademisi (AAO)** ve **Amerikan Optometri Derneği (AOA)** tarafından kabul gören *20-20-20 protokolünü* temel alır:

1. **Talens-Estarelles et al. (2023) - *Contact Lens and Anterior Eye* (PubMed ID: 36725458):** Yazılımsal hatırlatıcılarla 20-20-20 kuralının uygulanmasının dijital göz yorgunluğu ve göz kuruluğu semptomlarını anlamlı ölçüde azalttığı kanıtlanmıştır.
2. **Tsubota & Nakamori (1993) / Rosenfield (2011) - *NEJM* & *Ophthalmic & Physiological Optics*:** Ekran karşısında göz kırpma sıklığının %66'ya varan oranda azaldığı ve bilinçli kırpmanın kornea yüzeyini koruduğu saptanmıştır.

---

## 🛠️ Teknik Altyapı

- **Dil:** Kotlin
- **Arayüz:** Jetpack Compose & Material Design 3 (M3)
- **Mimari:** MVVM & Clean Architecture
- **Veritabanı:** Room Database + KSP
- **Arka Plan:** Android Foreground Service (`specialUse`) + Dinamik `BroadcastReceiver`
- **Minimum SDK:** Android 7.0 (API 24)
- **Hedef SDK:** Android 15 / 16 (API 36)

---

