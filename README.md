# UMTMusic

<img src="androidApp/src/main/res/drawable-nodpi/umt_music.png" width="180" alt="UMTMusic">

UMTMusic, [SimpMusic](https://github.com/maxrave-dev/SimpMusic) 2.9.0 tabanlı bağımsız bir Android ve iOS forkudur. Orijinal proje ve katkıda bulunanlar için [kaynak belgeye](README.upstream.md) bakın. GPL-3.0 lisansı korunmuştur.

[Sürümler](https://github.com/umutlab/UMTMusic/releases) · Paket kimliği `com.umutlab.umtmusic`

## iOS

iOS 16 veya üstü gerekir. iOS sürümü Android ile aynı Kotlin ve Compose kodunu kullanır. Ses AVFoundation ile çalınır.

[UMTMusic iOS iş akışı](https://github.com/umutlab/UMTMusic/actions/workflows/ios.yml) imzasız bir IPA üretir. Başarılı bir çalışmanın sayfasından adı `UMTMusic-ios-unsigned` ile başlayan dosyalardan birini indirip arşivden çıkarın (GitHub oturumu gerekir). GitHub'da boş Mac yoksa aynı derleme [`codemagic.yaml`](codemagic.yaml) ile Codemagic'te elle başlatılabilir. IPA'yı Sideloadly veya AltStore gibi bir araçla kendi Apple hesabınızla imzalayarak yükleyin. Ücretsiz Apple hesabıyla yapılan imza 7 gün geçerlidir, sonra yeniden imzalamak gerekir.

Yedek dosyaları oturum bilgilerinizi içerir. Kimseyle paylaşmayın.

Mac üzerinde derleme ve teknik ayrıntılar için [iOS belgesine](docs/ios-port.md) bakın.

## Android derlemesi

JDK 21 ve Android SDK ile alt modülleri içeren bir klonda çalıştırın.

```sh
git submodule update --init --recursive
bash scripts/umt-prepare.sh
./gradlew exportLibraryDefinitions
./gradlew :androidApp:assembleRelease
```

Hazırlık betiği core içindeki GitHub güncelleme adresini bu depoya yönlendirir. Release sürümü UMTMusic sertifikasını doğrular. Kendi dağıtımınız için SharedViewModel içindeki releaseCert değerini kendi imza sertifikanızın SHA-256 özetiyle değiştirin. Geliştirme için :androidApp:assembleDebug kullanabilirsiniz.
