package com.demo.bank.limits.api;

import com.demo.bank.limits.application.LimitsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/limits")
public class LimitsController {

  private final LimitsService service;

  public LimitsController(LimitsService service) {
    this.service = service;
  }

  /**
   * Example:
   * GET /limits/check?customerId=C1&amountMinor=1000
   */
  @GetMapping("/check")
  public boolean check(@RequestParam String customerId,
                       @RequestParam long amountMinor) {
    return service.allow(customerId, amountMinor);
  }
}
