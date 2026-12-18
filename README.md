# UMTMusic

<img src="androidApp/src/main/res/drawable-nodpi/umt_music.png" width="180" alt="UMTMusic">

UMTMusic, [SimpMusic](https://github.com/maxrave-dev/SimpMusic) 2.9.0 tabanlı bağımsız bir Android forkudur. Orijinal proje ve katkıda bulunanlar için [kaynak belgeye](README.upstream.md) bakın. GPL-3.0 lisansı korunmuştur.

[Android sürümleri](https://github.com/umutlab/UMTMusic/releases) · Paket kimliği `com.umutlab.umtmusic`

## Derleme

JDK 21 ve Android SDK ile alt modülleri içeren bir klonda çalıştırın.

```sh
git submodule update --init --recursive
bash scripts/umt-prepare.sh
./gradlew exportLibraryDefinitions
./gradlew :androidApp:assembleRelease
```

Hazırlık betiği core içindeki GitHub güncelleme adresini bu depoya yönlendirir. Release sürümü UMTMusic sertifikasını doğrular. Kendi dağıtımınız için SharedViewModel içindeki releaseCert değerini kendi imza sertifikanızın SHA-256 özetiyle değiştirin. Geliştirme için :androidApp:assembleDebug kullanabilirsiniz.
