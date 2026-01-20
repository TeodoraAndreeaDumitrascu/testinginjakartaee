package org.testing.jakartaee.ejb;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import de.hilling.junit.cdi.CdiTestJunitExtension;
import org.mockito.Mock;
import testinginjakartaee.ejb.VisitorsBean;
import testinginjakartaee.ejb.VisitorsEmailMessageBean;
import testinginjakartaee.common.VisitorDto;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(CdiTestJunitExtension.class)
class VisitorsEmailMessageBeanTest {
    @Mock
    VisitorsBean visitorsBean;

    @Test
    void composeEmailText() {
        when(visitorsBean.getVisitors()).thenReturn(Arrays.asList(
                new VisitorDto("John Doe"),
                new VisitorDto("Jane Doe")
        ));

        VisitorsEmailMessageBean visitorEmailingBean = new VisitorsEmailMessageBean();
        String result = visitorEmailingBean.composeEmailMessage(visitorsBean.getVisitors());
        assertEquals("Your page has been visited by John Doe, Jane Doe", result);
    }
}