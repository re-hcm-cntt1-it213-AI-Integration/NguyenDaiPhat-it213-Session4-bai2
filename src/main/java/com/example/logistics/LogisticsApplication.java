package com.example.logistics;

import com.example.logistics.dto.IncidentExtraction;
import com.example.logistics.entity.IncidentReport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LogisticsApplication {

    private static final Logger log = LoggerFactory.getLogger(LogisticsApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(LogisticsApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo() {
        return args -> {
            log.info("--- BẮT ĐẦU CHẠY THỬ NGHIỆM PHƯƠNG ÁN 2 ---");

            try {
                // 1. Giả lập dữ liệu thô bóc tách từ LLM
                log.info("1. Khởi tạo Java Record IncidentExtraction (DTO) từ LLM...");
                IncidentExtraction extraction = new IncidentExtraction(
                    "Tai nan lien hoan tren cao toc",
                    "Km 45, Cao toc TP.HCM - Long Thanh",
                    "HIGH",
                    "Nguyen Van A",
                    "29A-123.45",
                    "Ba xe o to va cham lien hoan, khong co thuong vong ve nguoi, giao thong un tac keo dai.",
                    "2026-08-18 22:15:00"
                );
                log.info("DTO khoi tao thanh cong: {}", extraction);

                // 2. Chuyển đổi (Mapping) và Kiểm tra nghiệp vụ trước khi tạo Entity
                log.info("2. Chuyen doi (Mapping) tu DTO sang JPA Entity IncidentReport...");
                
                // Convert severity string từ DTO sang Entity Enum một cách an toàn
                IncidentReport.Severity severityEnum = IncidentReport.Severity.valueOf(extraction.severity());
                
                IncidentReport report = new IncidentReport(
                    extraction.title(),
                    extraction.location(),
                    severityEnum,
                    extraction.driverName(),
                    extraction.vehicleNumber(),
                    extraction.description(),
                    extraction.timestampStr()
                );
                
                log.info("Entity khoi tao va map thanh cong!");
                log.info("Chi tiet Entity - Title: '{}', Location: '{}', Severity: {}, Created At: {}", 
                    report.getTitle(), report.getLocation(), report.getSeverity(), report.getCreatedAt());

            } catch (Exception e) {
                log.error("Co loi xay ra trong qua trinh khoi tao: ", e);
            }

            log.info("--- KẾT THÚC CHẠY THỬ NGHIỆM PHƯƠNG ÁN 2 ---");
        };
    }
}
