# UMTMusic kaynak incelemesi

Bu inceleme 2.9.0 yayımlandıktan sonra dev dalında yapıldı. Yayımlanan 2.9.0 APK'sı bu değişiklikleri içermez.

[892302c için GitHub Actions sonuçları](https://github.com/umutlab/UMTMusic/actions/runs/50387995792) Android release derlemesinin tamamlandığını gösteriyor. data ve composeApp modüllerinde 30 JVM test grubundaki 205 testin tamamı geçti. Atlanan test yok. Yerelde yapılan 20 test de bu sayıya dahil.

## Düzeltilen davranışlar

| Alan | Değişiklik | Doğrulama |
| --- | --- | --- |
| Karışık çalma | Android, iOS ve masaüstü aynı sayfa hesabını kullanıyor. Geçersiz sayfa numaraları ve liste sınırını aşan başlangıçlar reddediliyor. | Boş, bozuk ve aşırı büyük sayfa numaraları ile 49/50/51 ve 99/100/101 elemanlı listeler |
| Süre ve dosya boyutu | Sayıya dönüştürülemeyen süre bilgileri için mevcut varsayılan değerler kullanılıyor. Geçersiz veya negatif Content-Length bilinmeyen boyut olarak ele alınıyor. | Kod incelemesi ve derleme |
| Ağ trafiği | 18 kapak görseli adresi ve arama önerisi isteği HTTPS kullanıyor. | Kaynak kontrolü. Canlı hizmetlere istek gönderilmedi. |
| Proxy | Adres etiketleri ve IP biçimleri doğrulanıyor. Port 1–65535 aralığında olmalı. Proxy kullanıcı adı, adresi ve portu ayar günlüklerinden çıkarıldı. | Geçerli ve hatalı IPv4, IPv6, alan adı ve port örnekleri |
| Şarkı sözü zamanları | Ayrıştırıcının üç basamaklı dakika aralığını aşan zaman kaydırma değerleri hata olarak bildiriliyor. | Long sınırları, kaydırma ve önceki ayrıştırıcı testleri |

## Kapsam ve sınırlar

- Kotlin 2.5.0 ayrıştırıcısı 1.431 Kotlin dosyası ve 31 Kotlin Gradle betiğinde sözdizimi hatası bildirmedi. Buna hazırlık betiğinin core içine eklediği iki dosya da dahil.
- ECC Kotlin ve güvenlik kontrol listelerine göre 1.711 kaynak ve yapılandırma dosyasında metin kalıpları tarandı. Kotlin dosyalarının 51'inde runBlocking, 163'ünde !! var. Bu sayılar kullanım sıklığına ilişkin işaretlerdir. Her kullanımın doğru olduğu sonucuna varılamaz.
- GitHub Actions, 7 Bash betiğinin sözdizimini ve 12 Python dosyasını kontrol etti. 182 XML, 47 JSON ve 7 diğer yapılandırma veya görsel dosyası ayrıştırıldı.
- Context7 sorguları Kotlin, Ktor ve Android ağ yapılandırması belgelerini kapsadı. Kotlin 2.5.0 için özel dizin bulunmadığından güncel sonuçlar döndü. Belge sonuçları her bir API kullanımını doğrulamak için yeterli değildi.
- ECC burada inceleme kılavuzları sağladı. Denetimler yerel araçlarla ve GitHub Actions ile çalıştırıldı. Kapsam tüm dosyaların satır satır insan incelemesini, sızma testi veya bağımlılık açıklarının tam envanterini içermez.
- iOS, Windows ve macOS paketleri derlenmedi. Gerçek cihazda ağ, eşitleme ve çalma testi yapılmadı. Yerel eşitleme için kullanılan HTTP bağlantıları ve Android'in genel açık metin izni korunuyor.

## Tekrarlama

Kaynakta core alt modülü 1670c8c sürümünde sabit. Değişiklikler scripts/umt-core.patch içinde izleniyor. Hazırlıktan sonra Git'in core dizinini değiştirilmiş göstermesi beklenir. Hazırlık betiği temiz kopyada üst üste iki kez denendi.

```sh
git submodule update --init --recursive
bash scripts/umt-prepare.sh
python3 scripts/check-sources.py
./gradlew exportLibraryDefinitions
./gradlew :data:jvmTest :composeApp:jvmTest --max-workers=2 --continue
./gradlew :androidApp:assembleRelease --max-workers=2
```
