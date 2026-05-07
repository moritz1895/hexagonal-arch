import org.jspecify.annotations.NullMarked;

@NullMarked
module ms.rohde.hexagonalarch.spring {
    requires ms.rohde.hexagonalarch.annotations;
    requires org.jspecify;
    requires spring.context;
    requires spring.core;
    requires spring.beans;
    exports ms.rohde.hexagonalarch.spring;
    opens ms.rohde.hexagonalarch.spring to spring.core, spring.beans;
}
