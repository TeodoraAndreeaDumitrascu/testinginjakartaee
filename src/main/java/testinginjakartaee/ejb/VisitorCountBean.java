package testinginjakartaee.ejb;

import jakarta.ejb.Stateless;

@Stateless
public class VisitorCountBean {
    public String getVisitorCountMessage(int count) {
        return "You are the third visitor";
    }
}