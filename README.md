# Лаб 15 — Git workflow, PR review ба CI

**Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

**Оюутан:** Г. Лувсанжал, B242270016 (`jal0115`)

**Хамтрагч:** Л. Мөнхжин, B242270094 ([Munkhjin12](https://github.com/Munkhjin12))

## Ажлын орчин

`results/versions.txt`-ийн гаралт:

```text
java version "23.0.1" 2024-10-15
Java(TM) SE Runtime Environment (build 23.0.1+11-39)
Java HotSpot(TM) 64-Bit Server VM (build 23.0.1+11-39, mixed mode, sharing)
Apache Maven 3.9.9
Maven home: /usr/share/maven
Java version: 23.0.1, vendor: Oracle Corporation, runtime: /usr/lib/jvm/jdk-23
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.12.117+deb13-amd64", arch: "amd64", family: "unix"
```

GitHub Actions орчинд Temurin JDK 17 ашигласан. Локал JDK 23 дээр Maven нь Java 17 target-аар хөрвүүлнэ. Starter build нь Checkstyle-ийн 0 зөрчилтэй, 4 тесттэй бөгөөд JaCoCo-ийн шалгалтыг хангасан ([лог](results/mvn-verify-start.txt)).

```bash
mvn -B verify
```

## 1. Main branch-ийн хамгаалалт

[Protect main ruleset](https://github.com/jal0115/lab15-sqat/rules/29922999) нь `main` буюу default branch-д үйлчилдэг бөгөөд Active төлөвтэй.

- Pull request-ээр өөрчлөлт оруулах шаардлагатай.
- Хамтрагчийн нэг approval шаардлагатай.
- `build` status check заавал амжилттай болсон байна.
- Feature branch нь main-ийн шинэчлэлттэй синхрон байна.
- Force push болон branch устгал хоригтой, bypass жагсаалт хоосон.

Main руу шууд push хийх оролдлогын бодит гаралт ([results/direct-push-rejected.txt](results/direct-push-rejected.txt)):

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## 2. PR #1 — multiply, divide

[PR #1 — feat: multiply and divide with tests](https://github.com/jal0115/lab15-sqat/pull/1)

`multiply(int a, int b)` нь хоёр бүхэл тоог үржүүлнэ. `divide(int a, int b)` нь ноогдворыг тэг рүү тасалж, хуваагч тэг үед `IllegalArgumentException` шиднэ. Өмнөх дөрвөн тестийг хадгалж үржүүлэлт, хуваалтын эерэг, сөрөг, тэг болон алдааны тохиолдлыг нэмсэн. Эхний build-д 11 тест тэнцсэн. Сөрөг хуваагчийн тест нэмсний дараа 12 тест бүгд тэнцэж, Checkstyle 0 зөрчилтэй, JaCoCo-ийн 80%-ийн босгыг хангасан ([лог](results/mvn-verify-pr1.txt), [CI](https://github.com/jal0115/lab15-sqat/actions/runs/50483800253)).

## 3. Харилцан code review

| Олдвор | Checklist-ийн чиглэл | Авторын хариу, хийсэн засвар |
|---|---|---|
| [Сөрөг хуваагчийн тест дутуу](https://github.com/jal0115/lab15-sqat/pull/1#discussion_r4981268604) | Зөв байдал, Тестүүд | Зөвшөөрсөн. `a6059c9` commit-д `divide(7, -2) == -3` тест нэмсэн. |
| [Классын Javadoc хуучин тайлбартай](https://github.com/jal0115/lab15-sqat/pull/1#discussion_r4981268614) | Уншигдах байдал | Зөвшөөрсөн. `6414b4f` commit-д дэмжиж буй дөрвөн үйлдлийг тайлбарласан. |

Мөнхжингийн [PR #1](https://github.com/Munkhjin12/lab15-sqat/pull/1)-д хоёр сөрөг үржигдэхүүн болон exception-ийн мессежийг шалгах талаар санал бичигдсэн. Хамтрагч нь `multiply(-3, -4) == 12` тест нэмж, exception-ийн мэдэгдлийг яг таарч байгааг тестэлснээ [хариултаар](https://github.com/Munkhjin12/lab15-sqat/pull/1#discussion_r4981004111) тайлбарласан. Эхний саналд хийсэн засварын [хариулт](https://github.com/Munkhjin12/lab15-sqat/pull/1#discussion_r4981086642) мөн хадгалагдсан.

## 4. PR #2 — CI хаалгыг зориуд унагаах

[PR #2 — percent calculation and CI gate demonstration](https://github.com/jal0115/lab15-sqat/pull/2)

| Commit | Checkstyle | JUnit | JaCoCo (line) | CI |
|---|---:|---:|---:|---|
| `4b17c08` | 6 зөрчил | ажиллаагүй | ажиллаагүй | [Улаан](https://github.com/jal0115/lab15-sqat/actions/runs/50483916446) |
| `7a826d6` | 0 зөрчил | 12/12 | 70%, босго 80% | [Улаан](https://github.com/jal0115/lab15-sqat/actions/runs/50483983145) |
| `d1e5cad` | 0 зөрчил | 16/16 | 100% (10/10 мөр) | [Ногоон](https://github.com/jal0115/lab15-sqat/actions/runs/50484081095) |

### 4.1. Checkstyle улаан

`Percent_Of` нэр, хаалтгүй `if`, зайгүй `*` болон `/` операторуудыг зориуд оруулсан. [Лог](results/pr2-1-checkstyle.txt)-ийн гол мөрүүд:

```text
Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'. [MethodName]
'if' construct must use '{}'s. [NeedBraces]
'*' is not followed by whitespace. [WhitespaceAround]
'*' is not preceded with whitespace. [WhitespaceAround]
'/' is not followed by whitespace. [WhitespaceAround]
'/' is not preceded with whitespace. [WhitespaceAround]
You have 6 Checkstyle violations.
BUILD FAILURE
```

Maven-ийн `validate` үе шатанд Checkstyle ажилладаг. Энэ үе шат амжилтгүй болбол дараагийн `compile`, `test`, `verify` үе шатанд хүрэхгүй учраас эхний логт Surefire болон JaCoCo шалгалт гараагүй.

### 4.2. JaCoCo улаан

Методын нэрийг `percentOf` болгож, хаалт ба операторын зайг зассан. Шинэ үйлдлийн тест хараахан нэмээгүй тул өмнөх 12 JUnit тест амжилттай болсон ч JaCoCo хамралтын хаалгыг унагав ([лог](results/pr2-2-coverage.txt)).

```text
You have 0 Checkstyle violations.
Tests run: 12, Failures: 0, Errors: 0, Skipped: 0
Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
BUILD FAILURE
```

### 4.3. Ногоон build

Бутархай хувь, тэг хуваагч, тэг хүртвэр болон сөрөг үр дүн гэсэн дөрвөн тест нэмж шалгав. `percentOf(1, 8) == 12.5` болон `percentOf(10, 0) == 0.0` нөхцөлийг хамруулсан. JaCoCo-ийн локал тайланд шугамын хамралт 10/10, салааны хамралт 4/4 буюу 100% гарсан ([лог](results/pr2-3-green.txt)).

```text
You have 0 Checkstyle violations.
Tests run: 16, Failures: 0, Errors: 0, Skipped: 0
All coverage checks have been met.
BUILD SUCCESS
```

## AI ашигласан байдал

ChatGPT болон Codex-ийн тусламжаар команд, анхны тест ба кодын санал, review-ийн засвар, PR #2-ын гурван үе шат, бодитоор ажиллуулсан Maven лог болон энэхүү README-ийг бэлтгэсэн. Оюутан өмнөх шатанд starter төслийг тохируулж, локал Maven шалгалтыг ажиллуулан feature branch-ийг GitHub-д push хийж, PR #1-ийг нээсэн. Commit, PR болон мөрийн сэтгэгдлийн түүх GitHub дээр байгаа. Хамтрагчийн бичсэн хоёр inline санал нь Мөнхжингийн GitHub хаягаар бүртгэгдсэн. Хүний review болон approval-ийн бодит төлөвийг PR-ийн review history-оос шалгана.

## Дүгнэлт

Хамтрагчийн review нь ногоон CI-тай кодод ч сөрөг хуваагчийн тест болон хуучирсан Javadoc зэрэг асуудал илэрч болохыг харууллаа. Checkstyle нэршил, хаалт болон зайны зургаан зөрчлийг автоматаар шалгаж илрүүлсэн. Өмнөх нэгжийн тестүүд бүгд тэнцсэн ч шинэ метод тестгүй байхад JaCoCo-ийн хамралтын хаалга 70% дээр унасан. Хоёр өөр улаан build-ийг тусдаа commit-д хадгалах нь алдааны шалтгааныг CI-ийн түүхээс тусгаарлан харахад тусалсан. Дөрвөн шинэ тест нэмсний дараа бүх гурван шалгалт амжилттай болсон. Жижиг PR болон богино хугацаанд feedback авах нь засварыг хянах, алдааг эрт засах боломж олгодог. Курсын цаашдын төслүүдэд PR review, автомат тест, хамралтын босго, хамгаалагдсан main бүхий энэ процессыг ашиглаж болно.
