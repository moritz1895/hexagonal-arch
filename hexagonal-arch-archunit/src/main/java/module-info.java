import org.jspecify.annotations.NullMarked;

@NullMarked
module ms.rohde.hexagonalarch.archunit {
    requires ms.rohde.hexagonalarch.annotations;
    requires org.jspecify;
    requires com.tngtech.archunit;
    exports ms.rohde.hexagonalarch.archunit;
}
