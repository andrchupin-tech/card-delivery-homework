package ru.netology;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class OrderDeliveryTest {

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.headless = Boolean.parseBoolean(System.getProperty("selenide.headless", "false"));
        Configuration.timeout = 15000;
        open("http://localhost:9999");
    }

    @Test
    void shouldSubmitOrder() {
        String date = LocalDate.now().plusDays(4)
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));

        $("[data-test-id='city'] input").setValue("Москва");

        $("[data-test-id='date'] input").clear();
        $("[data-test-id='date'] input").setValue(date);
        $("[data-test-id='date'] input").press(Keys.ENTER);

        $("[data-test-id='name'] input").setValue("Иванов Иван");
        $("[data-test-id='phone'] input").setValue("+79991234567");
        $(".checkbox__box").click();

        $("button.button_view_extra").shouldBe(visible).click();

        $("[data-test-id='notification']").shouldBe(visible, Duration.ofSeconds(20));
        $("[data-test-id='notification']").shouldHave(text("Встреча успешно забронирована"), Duration.ofSeconds(20));
    }
}