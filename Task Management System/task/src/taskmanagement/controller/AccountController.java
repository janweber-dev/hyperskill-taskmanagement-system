package taskmanagement.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import taskmanagement.request.AccountRequest;
import taskmanagement.service.AccountService;

@RestController
public class AccountController {

    public final AccountService accountService;

    AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @PostMapping("/api/accounts")
    @ResponseBody
    public ResponseEntity<String> accounts(@Valid @RequestBody AccountRequest account){
            this.accountService.accounts(account);

            return ResponseEntity.ok().build();
    }

    @GetMapping("/api/tasks")
    @ResponseBody
    public ResponseEntity<String> tasks(){
        return ResponseEntity.ok().build();
    }

}
