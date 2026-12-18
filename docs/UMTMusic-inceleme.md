# UMTMusic Android 2.9.0 incelemesi

Kaynak sürüm SimpMusic 36a4e3b ve core 1670c8c. İnceleme 18 Aralık 2026 tarihinde Android dağıtımı için yapıldı.

## Kapsam

- Alt modülle beraber 1.427 Kotlin dosyasında ECC Kotlin ilkelerine göre kalıp taraması yapıldı. GlobalScope ve birleştirme çakışması işareti görülmedi. 51 dosyada runBlocking, 163 dosyada !! ve 65 dosyada .toLong() bulundu. Bunlar inceleme adaylarıdır. Her çağrının çalışma koşulları ayrı ayrı doğrulanmadı.
- 182 XML dosyası ayrıştırıldı. Biçim hatası çıkmadı.
- Context7 üzerinden Android Developers belgeleri (/websites/developer_android) ile uyarlanabilir simge alanı, uygulama kimliği, manifest ve yedekleme kuralları kontrol edildi. Context7 doküman sorguları tüm kodun doğruluğunu kanıtlamaz.
- ECC güvenlik kontrol listesi kapsamında Android yedekleme ayarları, sürüm imzası ve derlemenin anahtar yönetimi gözden geçirildi. Sızma testi, kapsamlı bağımlılık denetimi, cihaz testi ve tüm platformların testleri yapılmadı.

## Değişiklikler

- Ayarlar ekranındaki güncelleme zamanı geçersizse toLongOrNull kullanılarak sıfıra dönülüyor. Bu metin oluşturulurken runBlocking kaldırıldı.
- Android otomatik yedeklemesi kapatıldı. Bulut ve cihaz aktarımı için dışlama yolları açıkça belirtildi. Uygulamanın kendi yedekleme işlevi ayrı çalışır.
- Paket kimliği com.umutlab.umtmusic oldu. Statik kısayollar yeni paketi açıyor. Kaynak sınıf adları ve Compose kaynak paketi korundu.
- Release doğrulaması UMTMusic sertifikasının SHA-256 değerine bağlı. GitHub Actions imzasız APK derler. İmzalama yerel olarak yapılır.
- Hazırlık betiği GitHub son sürüm sorgusunu fork adresine yönlendirir. Diğer güncelleme kanalları ve üçüncü taraf hizmetleri uçtan uca test edilmedi.
- Uygulama etiketi, varsayılan Android simgesi ve çeviriler güncellendi. Kaynak projenin atıfları ve alternatif simgeleri korundu.
