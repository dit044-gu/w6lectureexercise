# Week 6 lecture exercise

This code continues the DrawPolygons program from the Week 5 lecture exercise. No new code has been added, but functionality has been distributed from `DrawPolygons` into the `polygonModel`, `view2d` and `controller` packages, to adhere better to MVC.

We have also changed `PolygonFactory` to have instance methods instead of class methods, and written an interface that abstracts it, in preparation for exercise 2.

## Exercise 1: implement the Singleton pattern

Implement the Singleton pattern for `PolygonFactory`, so that there can only ever be one object of that class.

1. Add a class attribute (that is, a `static` variable) of type `PolygonFactory` to `PolygonFactory`.
2. Add a class method (that is, a `static` method) that returns a `PolygonFactory`. If the variable you created in step 1 is `null`, this method should create an object and put it in the variable. Then, return the contents of the variable.
3. Make the constructor of `PolygonFactory` private, and replace any calls to the constructor with calls to the method you just created.
4. Using Singleton for e.g. `PolygonMouseController` would also be possible, since we only ever use one. But it's a more dubious idea. Why?

## Exercise 2: implement the Decorator pattern

In this exercise, we will use the Decorator pattern to finally move the `paint()` methods from the model to the view. The `paint()` functionality will still be attached to the individual polygons, by adding an extra wrapper around them in the view. By adding a layer of abstraction over our factory, the model will be able to use these decorated polygons without depending on them!

This involves many steps and involves many moving parts, so don't worry if you don't make it all the way through in one sitting :)

1. Make `PolygonModel` depend only on the `IPolygonFactory` interface, instead of directly on `PolygonFactory`, by taking the factory as a construction parameter. This means you'll have to pass the factory as an argument when you construct the `PolygonModel`.
2. Make `getCorners()` public in `shapes.Polygon`, add it to the interface `adapter.Polygon`, and implement it using delegation in `adapter.PolygonWrapper`.
3. In the `view2d` package, add a class `DrawablePolygon` that implements the `Polygon` interface. This will be our decorator! It should have an instance variable of type `Polygon`. It should delegate all methods to this attribute except for `paint()`, which it should implement itself. You can grab the implementation from `Polygon.paint()`.
4. Still in the `view2d` package, make another implementation of the `IPolygonFactory` interface, that creates `DrawablePolygon` objects. Do this by first creating a `Polygon` using the pre-existing `PolygonFactory`, putting that polygon inside a `DrawablePolygon`, and returning the `DrawablePolygon`. (You may want to implement the Singleton pattern here too, but it's not strictly necessary).
5. When you construct the model in `DrawPolygons`, pass it the new factory implementation instead of the old one.
6. Remove `paint()` from the `adapter.Polygon` interface. This will lead to a problem in `PolygonView`, since we now no longer know that polygons have a `paint()` method. We'll work around this for now by replacing `currentPolygon.paint(g)` with `((DrawablePolygon)currentPolygon).paint(g)`.
7. Finally, remove all other traces of `paint()` from the `polygonModel` subpackages. If everything went well in the steps above

### Bonus tasks

We're done now! If you managed all that, here are some prompts for further things to do or think about:

8. Is it safe for `getCorners()` to return the list of points as it does? Or do we need defensive copying?
9. A *much* simpler solution would have been to, after step 2, instead move the `paint()` code from `shapes.Polygon` into the `PolygonView` class, as a helper method that takes a `Polygon` as argument. What (if anything) do we gain by using the Decorator Pattern instead?
10. Add some further decorators that we can stack on top of `DrawablePolygon`s. For example, maybe we can add a layer to give polygons a random colour?
11. Arguably, the model update clock that's still in `DrawPolygons` should be in the application. If we want move it there without introducing dependencies from model to view, what changes are necessary?
12. The cast we added in step 6 is unsatisfying: we'll crash if the model ever contains any undrawable polygons. Think about how this can be made safe(r).
