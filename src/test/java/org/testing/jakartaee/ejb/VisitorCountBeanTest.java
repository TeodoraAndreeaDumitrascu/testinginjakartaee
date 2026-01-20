package org.testing.jakartaee.ejb;

import de.hilling.junit.cdi.CdiTestJunitExtension;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import testinginjakartaee.ejb.VisitorCountBean;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(CdiTestJunitExtension.class) // Aceasta este magia care pornește containerul CDI
class VisitorCountBeanTest {

    @Inject // Containerul simulat îți oferă obiectul gata configurat
    private VisitorCountBean visitorCountBean;

    @Test
    void getVisitorMessage() {
        // arrange
        int count = 3;

        // act
        String message = visitorCountBean.getVisitorCountMessage(count);

        // assert
        assertEquals("You are the third visitor", message);
    }
}