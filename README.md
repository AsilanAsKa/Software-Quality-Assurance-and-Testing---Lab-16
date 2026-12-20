# Лаб 16 — Эцсийн нэгтгэсэн даалгавар

## Java болон Maven хувилбар

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment (build 17.0.21.1+2-1-24.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.21.1+2-1-24.04.1-Ubuntu, mixed mode, sharing)
[1mApache Maven 3.8.7[m
Maven home: /usr/share/maven
Java version: 17.0.21.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "7.0.0-44-generic", arch: "amd64", family: "unix"
```


**Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест  
**Оюутан:** Серикбай Асилан
**Оюутны код:** B232270115  
**Он:** 2026

## 1. Төслийн тухай

Энэхүү төсөл нь кино театрын тасалбарын үнийг нас, амралтын өдөр болон бүлгийн хэмжээнээс хамааруулан тооцдог `TicketPricing` классын тест ба чанарын баталгаажуулалтыг хэрэгжүүлнэ.

## 2. Ашигласан технологи

| Технологи | Хувилбар |
|---|---|
| Java | OpenJDK 17.0.21.1 |
| Maven | 3.8.7 |
| JUnit | JUnit 5 |
| Checkstyle | 3.3.1 |
| JaCoCo | 0.8.12 |
| PIT | Mutation Testing |
| CI | GitHub Actions |

Хувилбарын дэлгэрэнгүй мэдээлэл: `results/versions.txt`

## 3. Тест дизайн

Тестийн загварыг `test-design.md` файлд Equivalence Partitioning (EP) болон Boundary Value Analysis (BVA) аргаар боловсруулсан.

Насны заагууд:
- 0–5: үнэгүй
- 6–17: 5000₮
- 18–64: 10000₮
- 65–120: 4000₮
- -1 болон 121: IllegalArgumentException

Бүлгийн хэмжээ:
- 1–9: хөнгөлөлтгүй
- 10 ба түүнээс дээш: 15% хөнгөлөлт

Амралтын өдөр суурь үнэд 20% нэмэгдэл тооцно.

## 4. Илрүүлсэн алдаа ба засвар

| № | Файлын мөр | Алдаатай код | Алдааны төрөл | Спецификацийн шаардлага | Илрүүлсэн тест | Хүлээгдсэн / Бодит |
|---|---|---|---|---|---|---|
| 1 | `TicketPricing.java:36` | `age <= 6` | Заагийн утгын алдаа | 0–5 нас үнэгүй, 6 нас 5000₮ | `ageBoundaries(6, 5000)` | 5000₮ / 0₮ |
| 2 | `TicketPricing.java:42` | `age > 65` | Заагийн утгын алдаа | 65–120 нас 4000₮ | `ageBoundaries(65, 4000)` | 4000₮ / 10000₮ |
| 3 | `TicketPricing.java:55` | `price / 20` | Тооцооллын алдаа | Амралтын өдөр 20% нэмэгдэнэ | `weekendExactIncrease()` | 12000₮ / 10500₮ |

Эдгээр алдааг `src/main/java/mn/edu/must/sqat/TicketPricing.java` файлд зассан.

- `age <= 6` → `age <= 5`
- `age > 65` → `age >= 65`
- `price / 20` → `price / 5`

## 5. Тестийн үр дүн

### Засварын өмнө

`results/mvn-test-red.txt` файлд хадгалсан.

- Нийт тест: 22
- Амжилтгүй: 4
- Алдаа: 0

### Засварын дараа

`results/mvn-verify-fixed.txt` файлд хадгалсан.

- Нийт тест: 22
- Амжилттай: 22
- Амжилтгүй: 0
- Checkstyle: 0 зөрчил
- JaCoCo: coverage шаардлага хангасан
- Maven: BUILD SUCCESS

## 6. Mutation Testing

PIT ашиглан тестийн чанарыг хэмжсэн.

### Засварын өмнөх үр дүн

`results/pit-before.txt`

- Нийт мутаци: 31
- Илрүүлсэн мутаци: 23
- Амьд үлдсэн мутаци: 8
- Mutation score: 74%

### Засварын дараах үр дүн

`results/pit-after.txt`

- Нийт мутаци: 31
- Илрүүлсэн мутаци: 31
- Амьд үлдсэн мутаци: 0
- Mutation score: 100%
- Мөрийн хамрах хүрээ: 18/18 (100%)
- Тестийн тоо: 112

### Үр дүнгийн харьцуулалт

PIT-ийн Mutation score 74%-аас 100% болж өссөн.
Өмнө нь 8 мутаци амьд үлдэж байсан бол одоогийн 22 тестээр
нийт 31 мутацийг бүгдийг нь илрүүлсэн.

## 7. CI болон GitHub

GitHub Actions ашиглан Maven build болон тестүүдийг автоматаар ажиллуулсан.

`main` branch-д Ruleset тохируулж, өөрчлөлтийг Pull Request-ээр оруулах шаардлага тавьсан.

`results/direct-push-rejected.txt` файлд `main` руу шууд push хийхэд GitHub хориглосон үр дүнг хадгалсан.

## 8. Дүгнэлт

Энэхүү лабораторийн ажлаар программ хангамжийн тестийн загвар боловсруулах, хэрэгжүүлэх болон чанарыг хэмжих аргуудыг хэрэгжүүллээ. Equivalence Partitioning болон Boundary Value Analysis ашиглан тестийн тохиолдлуудыг тодорхойлсон. Эхний найман тест бүгд амжилттай байсан боловч энэ нь программ бүрэн зөв гэсэн үг биш байв. Нэмэлт заагийн тестүүдээр насны ангилал болон амралтын өдрийн нэмэгдэлтэй холбоотой гурван алдааг илрүүлсэн. Илэрсэн алдаануудыг үндсэн кодод засварласан. Засварын дараа нийт 22 тест амжилттай ажилласан. Checkstyle болон JaCoCo шалгалтууд амжилттай болсон. GitHub Actions ашиглан CI ажиллагааг баталгаажуулж, main branch-д хамгаалалтын дүрэм тохируулсан. Эцэст нь PIT ашиглан тестийн чанарыг хэмжихэд эхний Mutation score 74% байсан бол засварын дараа 100% болсон. Нийт 31 мутацийг бүгдийг нь илрүүлж, амьд үлдсэн мутаци үлдээгүй.

## 9. Нотлох баримтууд

- `results/versions.txt`
- `results/mvn-test-red.txt`
- `results/mvn-verify-fixed.txt`
- `results/pit-before.txt`
- `results/pit-after.txt`
- `results/direct-push-rejected.txt`
- `results/mvn-verify-start.txt`
- `results/pit-start.txt`

- `results/jacoco-start.csv` — JaCoCo-ийн эхний хэмжилтийн үр дүн.
