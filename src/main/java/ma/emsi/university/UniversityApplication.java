package ma.emsi.university;

import ma.emsi.university.entities.Product;
import ma.emsi.university.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class UniversityApplication implements CommandLineRunner {
    @Autowired
    private ProductRepository productRepository;
    public static void main(String[] args) {
        SpringApplication.run(UniversityApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        productRepository.save(new Product(null,"Computer",4300,3));
        productRepository.save(new Product(null,"Phone",8300,5));
        productRepository.save(new Product(null,"Printer",2300,8));
        List<Product> productList2 = productRepository.findAll();
        productList2.forEach(product -> {
            System.out.println(productList2.toString());
        });
        Product products = productRepository.findById(Long.valueOf(1)).get();
        System.out.println("***********************");
        System.out.println(products.getId());
        System.out.println(products.getName());
        System.out.println(products.getPrice());
        System.out.println(products.getQuantity());
        System.out.println("***********************");
        System.out.println("-------------------------");


        List<Product> c = productRepository.findByNameContains("C");
        c.forEach(product -> {
            System.out.println(product);
        });
        System.out.println("||||||||||||||||||||||||||||||||||");
        List<Product> productList = productRepository.search("%C%");
        productList.forEach(p -> {
            System.out.println(p);
        });
        System.out.println("||||||||||||||||||||||||||||||||||");
        List<Product> productList3 = productRepository.findByPriceGreaterThan(3000);
        productList3.forEach(p -> {
            System.out.println(p);
        });


    }
}
