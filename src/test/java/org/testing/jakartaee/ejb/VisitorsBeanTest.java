package org.testing.jakartaee.ejb;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import de.hilling.junit.cdi.CdiTestJunitExtension;
import jakarta.inject.Inject;
import testinginjakartaee.ejb.VisitorsBean;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(CdiTestJunitExtension.class)
class VisitorsBeanTest {
    @Inject
    VisitorsBean visitorsBean;

    @Test
    void addVisitor() {
        visitorsBean.addVisitor("John Doe");
        assertEquals(1, visitorsBean.getVisitors().size());
    }
}