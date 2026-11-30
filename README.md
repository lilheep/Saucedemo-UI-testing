# Автотесты для Saucedemo (Java + Selenide)

![Tests](https://github.com/lilheep/Saucedemo-UI-testing/actions/workflows/tests.yaml/badge.svg)

- Тестируемый сервис: https://www.saucedemo.com
- Allure-отчёт последнего запуска: https://lilheep.github.io/Saucedemo-UI-testing/

UI-автотесты на Java для демо-магазина Saucedemo. Покрыты вход, каталог, корзина и оформление заказа.

## Стек

Java 25, Maven, Selenide, JUnit Jupiter, Allure 3, Lombok. Запуск в CI через GitHub Actions, отчёт на GitHub Pages. Версии смотри в `pom.xml`.

## Запуск

Нужны JDK и Chrome.

```
mvn clean test                      # все тесты
mvn clean test -Dheadless=true      # без окна браузера
mvn clean test -Dgroups=smoke       # только smoke
mvn clean test -Dtest=LoginTest     # один класс
```

Отчёт локально (один раз: `npm install -g allure`):

```
allure serve target/allure-results
```

## CI и отчёт

На каждый push GitHub Actions запускает тесты в браузере без окна, собирает Allure-отчёт и публикует его на GitHub Pages. Ссылка на отчёт всегда одна и та же, по ней виден последний запуск. Запустить вручную можно во вкладке Actions. Сценарий лежит в `.github/workflows/tests.yaml`.

## Подход

- Page Object: локаторы только в `pages/`, проверки только в `tests/`.
- Тесты независимы: каждый сам логинится, браузер закрывается после каждого.
- Названия и цены товаров не зашиты в тесты, читаются со страницы.
- Для наборов данных использую параметризованные тесты.

Логины и пароль Saucedemo публичные, они написаны на странице входа.

## Тесты

- **LoginTest:** вход под standard_user, performance_glitch_user и problem_user; ошибка для locked_out_user; неверные данные (неверный пароль, несуществующий логин, логин в верхнем регистре, пустой логин, пустой пароль, оба поля пустые); закрытие сообщения об ошибке; скрытие символов пароля; выход из аккаунта; доступ к `/inventory.html` без входа.
- **ProductTest:** отображение карточек товаров (картинка, название, описание, цена, кнопка Add to cart).
- **ProductCardTest:** добавление и удаление товаров в каталоге, смена кнопки Add to cart / Remove, счётчик корзины.
- **CartTest:** содержимое корзины (название, цена, описание, количество), несколько товаров и их порядок, пустая корзина, удаление товара, кнопка Continue Shopping.
- **CheckoutTest:** сквозное оформление заказа, валидация обязательных полей формы (имя, фамилия, индекс), Back Home после заказа, скачивание PDF-чека.
