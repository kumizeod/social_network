/*package com.openisle.service;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ResendEmailSender extends EmailSender {

  @Value("${resend.api.key}")
  private String apiKey;

  @Value("${resend.from.email}")
  private String fromEmail;

  private final RestTemplate restTemplate = new RestTemplate();

  @Override
  @Async("notificationExecutor")
  public void sendEmail(String to, String subject, String text) {
    String url = "https://api.resend.com/emails"; // hypothetical endpoint

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    headers.set("Authorization", "Bearer " + apiKey);

    Map<String, String> body = new HashMap<>();
    body.put("to", to);
    body.put("subject", subject);
    body.put("text", text);
    body.put("from", "openisle <" + fromEmail + ">");

    HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);
    restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
  }
}*/


package com.openisle.service;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ResendEmailSender extends EmailSender {

  @Value("${resend.api.key}")
  private String apiKey;

  @Value("${resend.from.email}")
  private String fromEmail;

  // 这里的 RestTemplate 其实不需要了，但为了不报错可以留着
  private final RestTemplate restTemplate = new RestTemplate();

  @Override
  @Async("notificationExecutor")
  public void sendEmail(String to, String subject, String text) {
    // ================================================================
    // 🚧 开发测试模式：模拟发送邮件 🚧
    // 不再向 Resend 发送请求，直接打印到控制台
    // ================================================================

    System.out.println("\n\n");
    System.out.println("############################################################");
    System.out.println("#                 模拟邮件发送 (MOCK EMAIL)                #");
    System.out.println("############################################################");
    System.out.println("📧 收件人 (To):      " + to);
    System.out.println("📨 发件人 (From):    " + fromEmail);
    System.out.println("📝 主题 (Subject):   " + subject);
    System.out.println("------------------------------------------------------------");
    System.out.println("📄 正文内容 (Text):");
    System.out.println(text);
    System.out.println("############################################################");
    System.out.println("\n\n");

    // ============ 下面是原来的真实发送逻辑 (已注释) ============
    /*
    String url = "https://api.resend.com/emails";

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    headers.set("Authorization", "Bearer " + apiKey);

    Map<String, String> body = new HashMap<>();
    body.put("to", to);
    body.put("subject", subject);
    body.put("text", text);
    body.put("from", "openisle <" + fromEmail + ">");

    HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);
    restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
    */
  }
}