package testinginjakartaee.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import testinginjakartaee.common.VisitorDto;
import java.util.List;
import java.util.ArrayList;

@Stateless
public class VisitorsBean {
    @PersistenceContext
    private EntityManager entityManager;

    private List<VisitorDto> visitors = new ArrayList<>();

    public void addVisitor(String name) {
        visitors.add(new VisitorDto(name));
    }

    public List<VisitorDto> getVisitors() {
        return visitors;
    }
}