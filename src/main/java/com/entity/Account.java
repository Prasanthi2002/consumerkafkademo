
package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
/*
 * mysql> select * from wipro_kafkazoo_account;
+------+---------+----------+
| id   | balance | name     |
+------+---------+----------+
| 1111 |  196899 | Thananya |
| 2222 |  102000 | Abi      |
| 8979 |  836379 | Sairam   |
+------+---------+----------+
3 rows in set (0.00 sec)
 */
@Entity
@Table(name="wipro_kafkazoo_account")
public class Account {

    @Id
    private Long id;
    private String name;
    private double balance;

    public Account() {}

    public Account(Long id, String name, double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}
