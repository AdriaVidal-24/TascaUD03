# Rellotge digital amb alarma (JavaBean)

Component visual Java Swing fet amb NetBeans que mostra un rellotge digital. Es pot inserir en qualsevol interfície des de la paleta de NetBeans, permet triar el format de 12 o 24 hores i programar una alarma que llança un esdeveniment quan arriba l'hora indicada.

## Afegir el component a la paleta

1. Obre el projecte `vidal_ruiz_adria_DI03_Tasca` amb NetBeans (projecte Maven).
2. Fes **Clean and Build**. El fitxer `vidal_ruiz_adria_DI03_Tasca-1.0-SNAPSHOT.jar` es genera a la carpeta `target/`.
3. Botó dret sobre la paleta > **Palette Manager** > **Add from JAR...** > tria el `.jar` > selecciona `RellotgeDigital` > escull la categoria (per exemple, *Beans*).
4. Ja pots arrossegar el rellotge a qualsevol `JFrame` o `JDialog`.

## Estructura

- `cat.paucasesnoves.rellotge`
  - `RellotgeDigital`: el component. Hereta de `JLabel`, implementa `Serializable` i té un constructor sense paràmetres. Un `javax.swing.Timer` actualitza l'hora cada segon i comprova l'alarma.
  - `AlarmaEvent`: classe que hereta d'`EventObject`. És l'esdeveniment que es llança quan sona l'alarma i porta el missatge configurat.
  - `AlarmaListener`: interfície amb el mètode `alarmaActivada(AlarmaEvent e)` que ha d'implementar qui vulgui reaccionar a l'alarma.
- `cat.paucasesnoves.rellotge.prova`
  - `FormulariProva`: formulari de prova amb el rellotge inserit.

## Propietats

| Propietat | Tipus | Descripció |
|---|---|---|
| `format24h` | `boolean` | `true` mostra l'hora en format de 24 hores; `false`, en format de 12 hores (AM/PM). |
| `alarmaActiva` | `boolean` | Activa o desactiva l'alarma. |
| `horaAlarma` | `int` | Hora de l'alarma (0-23). |
| `minutAlarma` | `int` | Minut de l'alarma (0-59). |
| `missatgeAlarma` | `String` | Missatge que es mostra quan sona l'alarma. |

Totes tenen getter i setter públics, així que apareixen al panell de propietats de NetBeans.

## Esdeveniment d'alarma

Quan l'alarma està activa i l'hora i el minut actuals coincideixen amb els programats, el rellotge crida `alarmaActivada` de tots els listeners registrats (una sola vegada per minut). Des de NetBeans es pot capturar amb botó dret sobre el rellotge > **Events > Alarma > alarmaActivada**, o per codi:

```java
rellotgeDigital1.addAlarmaListener(e -> JOptionPane.showMessageDialog(this, e.getMissatge()));
```

## Prova

Executa el projecte (**Run Project**, F6). S'obre `FormulariProva`, que:

- mostra el rellotge en format de 12 hores (propietat `format24h` desactivada). La casella **Format de 24 hores** permet canviar el format en qualsevol moment.
- en obrir-se, programa automàticament una alarma per al minut següent, així que en menys d'un minut salta el missatge.
- amb els selectors d'hora i minut i el camp de missatge es pot programar una altra alarma (**Programar alarma**) o desactivar-la (**Desactivar alarma**).
- quan arriba l'hora, captura l'esdeveniment `alarmaActivada`, mostra un `JOptionPane` amb el missatge i desactiva l'alarma.
