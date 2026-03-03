// Interface pentru vizitatorii care pot vizita entități și pot aplica comportamente
public interface Visitor<T extends Entity> {
    void visit(T entity);
}
