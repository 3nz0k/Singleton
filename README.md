# Diagramme de Classe

Voici le diagramme de classe de la classe `PasswordVault`
<br>
![Image ddc passwordvault](https://cdn-0.plantuml.com/plantuml/png/TO_12i8m38RlUOeSD-PUO8onenu4OU0zh64MQZlQR1x4TxUwzZ31IqB2_tqXVH3oijmDZ8P2m4ii3-VLbHOZs0xQJeR5sGwVK6iRqtRaPX-3UavZWqSAjpFDxI0-eWVSUWTGxv2YX6fYEILXKUAlioAbygROB1ZOhthaR4N9Tp_uwhJwIlzGCPCuU47FLiMdtm00)

Code plantUML pour générer le diagramme d'au dessus :
```
@startuml
class PasswordVault <Singleton> {
-instance: PasswordVault
-password: HashMap<String, String>

-PasswordVault()
+getInstance() : PasswordVault
+addPassword(String service, String tpassword) : void
+getPassword(String service) : String
}
@enduml
```
