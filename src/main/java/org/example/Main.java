package org.example;

import org.example.controller.ShortUrlController;
import org.example.databaseObject.DBWrapper;
import org.example.databaseObject.URLDataRepository;
import org.example.entites.ShortUrl;
import org.example.entites.SourceUrl;
import org.example.managers.ShortUrlGeneratorManager;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
//        // to see how IntelliJ IDEA suggests fixing it.
//        System.out.printf("Hello and welcome!");
//
//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            System.out.println("i = " + i);
//        }

        URLDataRepository repository = new DBWrapper();
        ShortUrlGeneratorManager manager = new ShortUrlGeneratorManager(repository);
        ShortUrlController controller = new ShortUrlController(manager);

        ShortUrl shortUrl1 = controller.getShortUrl(new SourceUrl("https://asfjkd.com/sfjkshfuhsfghsdbgvsdhvidovbwfhgweifhwefb?dushf", 1, 10));
        ShortUrl shortUrl2 = controller.getShortUrl(new SourceUrl("https://ewtewtr.com/sfjkshfuhsfghsdbgvsdhvidovbwfhgweifhwefb?dushf", 2, 10));
        ShortUrl shortUrl3 = controller.getShortUrl(new SourceUrl("https://cdvbsd.com/sfjkshfuhsfghsdbgvsdhvidovbwfhgweifhwefb?dushf", 3, 10));
        ShortUrl shortUrl4 = controller.getShortUrl(new SourceUrl("https://opqp.com/sfjkshfuhsfghsdbgvsdhvidovbwfhgweifhwefb?dushf", 3, 10));
        ShortUrl shortUrl5 = controller.getShortUrl(new SourceUrl("https://weqw.com/sfjkshfuhsfghsdbgvsdhvidovbwfhgweifhwefb?dushf", 2, 10));
        ShortUrl shortUrl6 = controller.getShortUrl(new SourceUrl("https://zxczc.com/sfjkshfuhsfghsdbgvsdhvidovbwfhgweifhwefb?dushf", 1, 10));

        System.out.println("SIDLOG:: output urls = shortUrl1 = " + shortUrl1.urlPath);
        System.out.println("SIDLOG:: output urls = shortUrl2 = " + shortUrl2.urlPath);
        System.out.println("SIDLOG:: output urls = shortUrl3 = " + shortUrl3.urlPath);
        System.out.println("SIDLOG:: output urls = shortUrl4 = " + shortUrl4.urlPath);
        System.out.println("SIDLOG:: output urls = shortUrl5 = " + shortUrl5.urlPath);
        System.out.println("SIDLOG:: output urls = shortUrl6 = " + shortUrl6.urlPath);


        String originalUrl1 = controller.getOriginalUrl(shortUrl1);
        String originalUrl2 = controller.getOriginalUrl(shortUrl2);
        String originalUrl3 = controller.getOriginalUrl(shortUrl3);
        String originalUrl4 = controller.getOriginalUrl(shortUrl4);
        String originalUrl5 = controller.getOriginalUrl(shortUrl5);
        String originalUrl6 = controller.getOriginalUrl(shortUrl6);

        System.out.println("SIDLOG:: output urls = originalUrl1 = " + originalUrl1);
        System.out.println("SIDLOG:: output urls = originalUrl2 = " + originalUrl2);
        System.out.println("SIDLOG:: output urls = originalUrl3 = " + originalUrl3);
        System.out.println("SIDLOG:: output urls = originalUrl4 = " + originalUrl4);
        System.out.println("SIDLOG:: output urls = originalUrl5 = " + originalUrl5);
        System.out.println("SIDLOG:: output urls = originalUrl6 = " + originalUrl6);


        Thread t1 = new Thread();
        Thread t2 = new Thread();
        Thread t3 = new Thread();




    }
}