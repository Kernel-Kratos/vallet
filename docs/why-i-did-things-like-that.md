1. Not hardcoding routes in a java file
Reason: Most of the times api-gateway are depolyed with .jar so it becomes a headache if you want to add/remove a route because .jar is 
compiled binary and you will have to recompile for changes to be in effect.

So instead of hardcoding api-gateway will load routes from application.properties