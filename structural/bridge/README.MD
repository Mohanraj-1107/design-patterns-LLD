### Bridge pattern
1. Instead of combining two independent responsibilities into a single class, separate them into different class hierarchies.
2. Use composition to connect these hierarchies.
3. Both hierarchies can evolve independently without requiring changes to the other.
4. This avoids a large number of subclasses when multiple dimensions need to vary.