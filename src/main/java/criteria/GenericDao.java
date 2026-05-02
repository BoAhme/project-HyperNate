package criteria;

import Dao.DBConfig;
import org.hibernate.Session;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;

public class GenericDao<T> {

    private final Class<T> clazz;

    public GenericDao(Class<T> clazz) {
        this.clazz = clazz;
    }

    public List<T> findWithDynamicFilter(List<FilterQuery> filters, int pageNumber, int pageSize) {
        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
            CriteriaBuilder b = session.getCriteriaBuilder();
            CriteriaQuery<T> q = b.createQuery(clazz);
            Root<T> root = q.from(clazz);
            List<Predicate> preds = new ArrayList<>();

            if (filters != null) {
                for (FilterQuery f : filters) {
                    if (f.getAttributeName() == null || f.getOp() == null) continue;
                    String field = f.getAttributeName();
                    Object val = f.getAttributeValue();

                    switch (f.getOp()) {
                        case EQ:
                            preds.add(b.equal(root.get(field), val));
                            break;
                        case NEQ:
                            preds.add(b.notEqual(root.get(field), val));
                            break;
                        case GT:
                            preds.add(b.greaterThan(root.get(field), (Comparable) val));
                            break;
                        case GE:
                            preds.add(b.greaterThanOrEqualTo(root.get(field), (Comparable) val));
                            break;
                        case LT:
                            preds.add(b.lessThan(root.get(field), (Comparable) val));
                            break;
                        case LE:
                            preds.add(b.lessThanOrEqualTo(root.get(field), (Comparable) val));
                            break;
                        case LIKE:
                            preds.add(b.like(b.lower(root.get(field)), "%" + val.toString().toLowerCase() + "%"));
                            break;
                    }
                }
            }
            if (!preds.isEmpty()) {
                q.where(b.and(preds.toArray(new Predicate[0])));
            }

            return session.createQuery(q)
                    .setFirstResult((pageNumber - 1) * pageSize)
                    .setMaxResults(pageSize)
                    .getResultList();
        }
    }
}