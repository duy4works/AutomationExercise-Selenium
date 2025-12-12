plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // CHỐT: Selenium 4.27.0
    implementation("org.seleniumhq.selenium:selenium-java:4.27.0")

    // CHỐT: TestNG mới nhất
    testImplementation("org.testng:testng:7.10.2")

    // Log cho sạch đẹp
    testImplementation("org.slf4j:slf4j-simple:2.0.9")
}

tasks.test {
    // 1. Dòng này để chạy TestNG (đã có)
    useTestNG()

    // 2. THÊM ĐOẠN NÀY VÀO:
    testLogging {
        // Cho phép hiện System.out.println ra màn hình console
        showStandardStreams = true

        // (Tùy chọn) Hiện thêm thông tin sự kiện
        events("passed", "skipped", "failed", "standardOut", "standardError")
    }
}