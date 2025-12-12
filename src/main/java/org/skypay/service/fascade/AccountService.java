package org.skypay.service.fascade;

public interface AccountService {

    void deposit(int amount);
    void withdraw(int amount);
    void printStatement();

}
