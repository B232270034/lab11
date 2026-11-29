# Лаборатори №11 — Mutation Testing

**Оюутны нэр:** Ц.Мөнхжин
**Оюутны код:** B232270034
**Хичээл:** F.CSA313
**Сэдэв:** PIT-ээр тестийн чанарыг хэмжих

## 1. Ажилласан орчин

- OS: Ubuntu Linux (WSL2)
- JUnit: 5
- JaCoCo: 0.8.12
- PIT: 1.16.1
- Mutation operators: STRONGER

### Java болон Maven хувилбар

```text
openjdk version "17.0.21.0.3" 2026-10-24
OpenJDK Runtime Environment (build 17.0.21.0.3+1-1-26.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.21.0.3+1-1-26.04.1-Ubuntu, mixed mode, sharing)
[1mApache Maven 3.9.12[m
Maven home: /usr/share/maven
Java version: 17.0.21.0.3, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.18.54.1-microsoft-standard-wsl2", arch: "amd64", family: "unix"
```

## 2. Анхны хэмжилт

| Үзүүлэлт | Үр дүн |
|---|---:|
| JUnit tests | 6 |
| Failures | 0 |
| Errors | 0 |
| Line Coverage | 100% (25/25) |
| Branch Coverage | 92.68% (38/41) |
| Instruction Coverage | 100% (152/152) |
| Generated mutations | 63 |
| Killed mutations | 17 |
| Survived mutations | 46 |
| No coverage | 0 |
| Mutation Coverage | 27% |
| Test Strength | 27% |

### JaCoCo тайлан

![JaCoCo starter](results/jacoco-start.png)

### PIT-ийн анхны хэмжилт

```text
Generated 63 mutations Killed 17 (27%)
Mutations with no coverage 0. Test strength 27%













q
eof

## 3. Хэсэг A — Амьд мутантуудын ангилал

| Мөр | PIT мутацийн тайлбар | Тоо | Ангилал | Үндэслэл ба арга хэмжээ |
|---|---|---:|---|---|
| 20 | changed conditional boundary | 2 | Тест дутуу | 0 болон 100 утгын зөвшөөрөгдөх төлөв өөрчлөгдөнө. Зааг тест нэмнэ. |
| 23 | changed conditional boundary | 1 | Тест дутуу | 90 онооны дүн өөрчлөгдөнө. |
| 23 | replaced return value with empty string | 1 | Тест дутуу | A биш хоосон утга буцаана. assertEquals ашиглана. |
| 23 | removed conditional - comparison true/false | 2 | Тест дутуу | A дүнгийн сонголт өөрчлөгдөнө. |
| 24 | changed conditional boundary | 1 | Тест дутуу | 80 онооны дүн өөрчлөгдөнө. |
| 24 | replaced return value with empty string | 1 | Тест дутуу | B биш хоосон утга буцаана. |
| 24 | removed conditional - comparison true/false | 2 | Тест дутуу | B дүнгийн сонголт өөрчлөгдөнө. |
| 25 | changed conditional boundary | 1 | Тест дутуу | 70 онооны дүн өөрчлөгдөнө. |
| 25 | replaced return value with empty string | 1 | Тест дутуу | C биш хоосон утга буцаана. |
| 25 | removed conditional - comparison true/false | 2 | Тест дутуу | C дүнгийн сонголт өөрчлөгдөнө. |
| 26 | changed conditional boundary | 1 | Тест дутуу | 60 онооны дүн өөрчлөгдөнө. |
| 26 | replaced return value with empty string | 1 | Тест дутуу | D биш хоосон утга буцаана. |
| 26 | removed conditional - comparison true/false | 2 | Тест дутуу | D дүнгийн сонголт өөрчлөгдөнө. |
| 27 | replaced return value with empty string | 1 | Тест дутуу | F биш хоосон утга буцаана. |
| 36 | Changed switch default to be first case | 1 | Тест дутуу | Switch-ийн default салааны зан төлөвийг дан F дүн болон бүх үсгэн дүнгээр шалгана. |
| 38 | Replaced double addition with subtraction | 1 | Тест дутуу | B дүнгийн 3 оноог нэмэхийн оронд хасна. |
| 40 | Replaced double addition with subtraction | 1 | Тест дутуу | D дүнгийн 1 оноог нэмэхийн оронд хасна. |
| 44 | replaced double return with 0.0d | 1 | Тест дутуу | Бодит голчийн оронд 0 буцаана. |
| 48 | changed conditional boundary | 2 | Тест дутуу | Оролтын зөвшөөрөгдөх хязгаар өөрчлөгдөнө. |
| 48 | removed conditional - comparison true | 1 | Тест дутуу | Оролтын баталгаажуулалтын нөхцөл өөрчлөгдөнө. |
| 51 | removed conditional - equality true/false | 2 | Тест дутуу | Сахилгын зөрчлийн дүрэм өөрчлөгдөнө. |
| 52 | replaced int return with 0 | 1 | Тест дутуу | 100 хувийн тэтгэлгийн оронд 0 буцаана. |
| 52 | changed conditional boundary | 2 | Тест дутуу | GPA 3.8 болон кредит 15 зааг өөрчлөгдөнө. |
| 52 | removed conditional - comparison true/false | 4 | Тест дутуу | 100 хувийн тэтгэлэг олгох нөхцөл өөрчлөгдөнө. |
| 53 | replaced int return with 0 | 1 | Тест дутуу | 70 хувийн тэтгэлгийн оронд 0 буцаана. |
| 53 | changed conditional boundary | 2 | Тест дутуу | GPA 3.4 болон кредит 12 зааг өөрчлөгдөнө. |
| 53 | removed conditional - comparison true/false | 4 | Тест дутуу | 70 хувийн тэтгэлгийн нөхцөл өөрчлөгдөнө. |
| 54 | replaced int return with 0 | 1 | Тест дутуу | 50 хувийн тэтгэлгийн оронд 0 буцаана. |
| 54 | changed conditional boundary | 1 | Тест дутуу | GPA 3.0 заагийн үр дүн өөрчлөгдөнө. |
| 54 | removed conditional - comparison true/false | 2 | Тест дутуу | 50 хувийн тэтгэлгийн нөхцөл өөрчлөгдөнө. |

Нийт 46 амьд мутантыг ангилав. Ижил мөрөнд
ижил төрлийн мутациудыг тоогоор нэгтгэсэн.
Switch default мутантыг B2 хэмжилтийн дараа
дахин шинжилж эцсийн ангиллыг тогтооно.


## 4. Хэсэг B1 — Assertion сайжруулалт

Starter багцын assertNotNull болон муж шалгасан
assertTrue assertion-уудыг яг утгын assertEquals
болгон өөрчилсөн.

| Үзүүлэлт | Starter | B1 |
|---|---:|---:|
| Generated | 63 | 63 |
| Killed | 17 | 45 |
| Survived | 46 | 18 |
| Mutation Coverage | 27% | 71% |
| Test Strength | 27% | 71% |

Зөвхөн assertion сайжруулснаар нэмэлт 28 мутант
устаж, mutation score 44 нэгж хувиар өссөн.
Шинэ зааг тест энэ шатанд нэмээгүй.

GPA-ийн switch default мутант B1 дээр устсан тул
equivalent биш, тестийн assertion сул байсантай холбоотой.

Нотолгоо: [PIT B1](results/pit-B1.txt)

