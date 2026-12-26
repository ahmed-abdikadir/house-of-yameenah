package com.houseofyameenah.controller;

import com.houseofyameenah.config.GlobalModelAdvice;
import com.houseofyameenah.model.OrderStatus;
import com.houseofyameenah.repository.AppointmentRepository;
import com.houseofyameenah.repository.CustomerOrderRepository;
import com.houseofyameenah.repository.CustomerRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Controller
public class DashboardController {

    private final AppointmentRepository appointments;
    private final CustomerOrderRepository orders;
    private final CustomerRepository customers;

    public DashboardController(AppointmentRepository appointments,
                               CustomerOrderRepository orders,
                               CustomerRepository customers) {
        this.appointments = appointments;
        this.orders = orders;
        this.customers = customers;
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String route(Authentication auth) {
        return GlobalModelAdvice.isAdminUser(auth)
                ? "redirect:/admin/dashboard"
                : "redirect:/staff/dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String admin(Model model) {
        addStats(model);
        return "dashboard/admin";
    }

    @GetMapping("/staff/dashboard")
    public String staff(Model model) {
        addStats(model);
        return "dashboard/staff";
    }

    private void addStats(Model model) {
        LocalDate today = LocalDate.now();
        model.addAttribute("today", today);
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.plusDays(1).atStartOfDay();

        model.addAttribute("todayAppointments",
                appointments.findByAppointmentTimeBetweenOrderByAppointmentTimeAsc(start, end));
        model.addAttribute("queued", orders.countByStatus(OrderStatus.QUEUED));
        model.addAttribute("onHold", orders.findByStatusOrderByCreatedAtDesc(OrderStatus.ON_HOLD));
        model.addAttribute("recentOrders", orders.findTop10ByOrderByCreatedAtDesc());
        model.addAttribute("salesToday", orders.salesSince(start));
        model.addAttribute("customerCount", customers.count());
    }
}
