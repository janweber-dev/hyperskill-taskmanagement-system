package taskmanagement.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import taskmanagement.model.dto.AccountRequest;
import taskmanagement.model.dto.JwtToken;
import taskmanagement.model.dto.TaskRequest;
import taskmanagement.model.dto.TaskResponse;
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

    @PostMapping("/api/auth/token")
    @ResponseBody
    public JwtToken token(Authentication authentication  ){
        String jwtToken = accountService.issueJwtToken(authentication);

        return new JwtToken(jwtToken);
    }

}
