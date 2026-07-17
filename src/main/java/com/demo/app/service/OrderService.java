package com.demo.app.service;
import org.springframework.stereotype.Service;
import java.io.InputStreamReader;
import java.io.BufferedReader;
@Service
public class OrderService {
    public String generatePdfReport(String orderId) {
        StringBuilder sb = new StringBuilder();
        try {
            Process p = Runtime.getRuntime().exec("wkhtmltopdf /var/reports/" + orderId + ".html /var/reports/out.pdf");
            BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line;
            while ((line = r.readLine()) != null) { sb.append(line); }
        } catch (Exception e) {}
        return sb.toString();
    }
}