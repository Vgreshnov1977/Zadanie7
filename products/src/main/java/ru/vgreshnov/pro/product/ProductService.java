package ru.vgreshnov.pro.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vgreshnov.pro.errors.ErrorUser;
//import pro.errors.ErrorUser;
import ru.vgreshnov.pro.user.User;
import ru.vgreshnov.pro.user.UserDao;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductDao productDao;
    @Autowired
    private UserDao userDao;

    public void create(String acc, Double balance, String typeProduct, String name) {
        if (productDao.findByAcc(acc) == null) {
            productDao.save(new Product(acc, balance, typeProduct, userDao.findByUsername(name).getId()));
        } else {
            throw new ErrorUser("Error: Not unique acc " + acc);
        }
    }

    public void delete(String acc) {
        Product product = productDao.findByAcc(acc);
        productDao.delete(product);
    }

    public void deleteAll() {
        productDao.deleteAll();
    }

    public void update(String acc, String name) {
        User user = userDao.findByUsername(name);
        Product product = productDao.findByAcc(acc);
        if (user == null) {
            throw new ErrorUser("Error: Not find name " + name);
        }
        if (product == null) {
            throw new ErrorUser("Error: Not find acc " + acc);
        }
        product.setUser(user);
        productDao.save(product);
    }

    public void updateBalance(String acc, Double balance) {
        Product product = productDao.findByAcc(acc);
        if (product == null) {
            throw new ErrorUser("Error: Not find acc " + acc);
        }
        if (balance > product.getBalance()) {
            throw new ErrorUser("Error: acc balance less");
        }
        product.setBalance(product.getBalance() - balance);
        productDao.save(product);
    }

    public Product find(String acc) {
        return productDao.findByAcc(acc);
    }

    public List<Product> findAllByName(String name) {
        User user = userDao.findByUsername(name);
        if (user == null) {
            throw new ErrorUser("Error: Not find name " + name);
        }
        return productDao.findAllByUserId(user.getId());
    }

    public List<Product> findAll() {
        return productDao.findAll();
    }

}

