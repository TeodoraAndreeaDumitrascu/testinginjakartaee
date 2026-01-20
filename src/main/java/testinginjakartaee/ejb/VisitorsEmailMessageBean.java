package testinginjakartaee.ejb;

import jakarta.ejb.Stateless;
import testinginjakartaee.common.VisitorDto;
import java.util.List;
import java.util.stream.Collectors;

@Stateless
public class VisitorsEmailMessageBean {
    public String composeEmailMessage(List<VisitorDto> visitors) {
        String visitorNames = visitors.stream()
                .map(VisitorDto::getName)
                .collect(Collectors.joining(", "));
        return "Your page has been visited by " + visitorNames;
    }
}