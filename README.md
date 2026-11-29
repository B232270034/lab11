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
```

Line Coverage 100% боловч Mutation Coverage 27% байна.
Сул assertion-ууд 46 мутантыг илрүүлж чадаагүй.
Өндөр хамралт нь тестийн чанарыг дангаараа батлахгүй.

Нотолгоо: [PIT Starter](results/pit-start.txt)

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
Анхны 46 амьд мутант бүгд B1, B2 шатанд устсан.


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

## 5. Хэсэг B2 — Зааг утгын тестүүд

- LetterGrade: 90/89.99, 80/79.99, 70/69.99, 60/59.99, 0, 100.
- GPA: A, B, C, D, F болон холимог дүн.
- Scholarship: GPA 3.8, 3.4, 3.0, 0, 4.
- Credits: 15, 14, 12, 11, 0.
- Буруу оролт болон сахилгын зөрчил.

| Хэмжилт | Generated | Killed | Survived | Mutation Coverage | Test Strength |
|---|---:|---:|---:|---:|---:|
| Starter | 63 | 17 | 46 | 27% | 27% |
| B1 | 63 | 45 | 18 | 71% | 71% |
| B2 | 63 | 63 | 0 | 100% | 100% |

B1 шатанд 28, B2 шатанд 18 нэмэлт мутант устсан.
Бүх 63 мутант устсан тул анхны амьд мутантууд equivalent биш байсан.

![PIT final](results/pit-B2.png)

- [Starter](results/pit-start.txt)
- [B1](results/pit-B1.txt)
- [B2](results/pit-B2.txt)

## 6. Хэсэг C — Гар мутаци

52-р мөрийн gpa >= 3.8 нөхцөлийг gpa > 3.8 болгож өөрчилсөн.

| Үзүүлэлт | Үр дүн |
|---|---|
| Tests run | 29 |
| Failures | 1 |
| Errors | 0 |
| Exit code | 1 |
| Build | FAILURE |
| Expected | 100 |
| Actual | 70 |
| Унасан тест | scholarship_exact38And15_returns100 |
| Тестийн мөр | 153 |

```text
ScholarshipCalculatorTest.scholarship_exact38And15_returns100:153 expected: <100> but was: <70>
```

GPA яг 3.8 үед мутант 100 биш 70 буцаасан тул тест унасан.
git restore src/main командаар үндсэн кодыг сэргээсэн.
Сэргээсний дараа 29 тест бүгд амжилттай ажилласан.

- [Manual mutant](results/mvn-test-manual-mutant.txt)
- [Final tests](results/mvn-test-final.txt)

### Equivalent мутант

Анхны код:

```java
if (hasViolation) return 0;
```

Equivalent хувилбар:

```java
if (hasViolation == true) return 0;
```

Primitive boolean төрлийн хувьд хоёр нөхцөл ижил утгатай.
Функцийн зан төлөв өөрчлөгдөхгүй тул функциональ тест ялгааг илрүүлэхгүй.

## 7. Дүгнэлт

Line Coverage нь ажилласан кодын мөрийн хамралтыг хэмждэг.
Mutation Coverage нь тестийн алдаа илрүүлэх чадварыг хэмждэг.
Анхны тест 100 хувийн мөрийн хамралттай боловч mutation score 27 хувь байсан.
Assertion сайжруулснаар mutation score 71 хувь болсон.
Зааг тест нэмснээр mutation coverage 100 хувьд хүрсэн.
Гар мутацийн туршилтаар тест логикийн алдааг илрүүлсэн.
AI-гаар бичүүлсэн тест сул assertion болон дутуу зааг шалгалттай байж болох тул PIT-ээр шалгах шаардлагатай.
Mutation Coverage 100 хувь байх нь бүх боломжит алдааг илрүүлсэн гэсэн баталгаа биш.
