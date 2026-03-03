Tema POO - Partea 12- Munteanu Irina Daniela 322CC

Timp de implementare: 60-70 ore.
Grad de dificultate : 7/10

Dificultati: Unirea functionalitatii cu interfata grafica.

MOD DE RULARE:
Rularea fara interfata grafica se face in clasa Main.java ( alegand intre 
functia run si test).
Rularea cu interfata grafica se face in clasa GameApp.java.
Aceasta este clasa principală a aplicației, responsabilă de lansarea 
interfeței grafice. Utilizează metoda SwingUtilities.invokeLater. În cadrul 
ferestrei (JFrame), se încarcă inițial pagina de autentificare (LoginPage).

LoginPage
Această clasă oferă utilizatorului posibilitatea de a alege un tip de caracter 
și de a începe jocul.

Design Pattern: Factory
Utilizează clasa CharacterFactory pentru a crea instanța personajului (GCharacter)
pe baza tipului selectat de utilizator (WARRIOR, MAGE, ROGUE).

Funcționalitate principală:
Afișează un dropdown (JComboBox) pentru selecția tipului de caracter.
Include un buton pentru a începe jocul (Start Game), care redirecționează 
utilizatorul către GamePage, și un buton pentru ieșire (Quit).

GamePage
Aceasta este pagina principală a jocului. Include:

Design Pattern: Singleton
Constructorul GamePage este privat și utilizarea metodei getInstance asigură 
că o singură instanță a clasei este creată pe parcursul execuției jocului.

Funcționalitate principală:
Reprezintă grila jocului utilizând componente Swing precum JPanel și JButton.
Controlează logica deplasării pe grilă (nord, sud, est, vest).
Actualizează interfața pentru a reflecta evenimentele din celule, cum ar fi 
întâlnirea unui inamic, accesarea unui sanctuar sau descoperirea unui portal.
Include un sidebar cu informații despre caracterul jucătorului (nivel, experiență, 
sănătate, mană).
Controlează logica bătăliei cu inamicul.

Metode importante:
setGrid – generează dimensiunile grilei aleatoriu.
updateGrid – actualizează vizual butoanele grilei în funcție de starea fiecărei 
celule.
checkCellEvent – gestionează evenimentele specifice celulelor (sanctuar, inamic, 
portal, etc.).
openBattlePage – inițiază o bătălie cu un inamic.

AbilityPage
Este o pagină din cadrul jocului care permite jucătorului să aleagă și să folosească
abilități în timpul unei lupte.

Funcționalitate principală:
Afișează abilitățile disponibile ale jucătorului sub formă de butoane.
Permite utilizarea unei abilități, verificând dacă jucătorul are suficientă mană.
După folosirea abilității, scade mana, aplică daune inamicului și actualizează 
starea luptei.
Închide pagina curentă de abilități și revine la pagina de luptă.

Metode importante:
useAbility – folosește abilitatea aleasă, scade mana și aplică daune inamicului.
setLayout – organizează interfața grafică folosind BoxLayout.
JButton – fiecare abilitate este asociată unui buton care declanșează metoda useAbility.

EndPage
Această clasă este afișată la finalul unui nivel sau al jocului.

Afișează statistici finale despre progresul jucătorului utilizând metoda 
getFinalStats din grilă.
Include un buton pentru a relua jocul, care redirecționează utilizatorul 
către LoginPage.

