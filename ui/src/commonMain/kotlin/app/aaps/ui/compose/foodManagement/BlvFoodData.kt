package app.aaps.ui.compose.foodManagement

/**
 * Bundled Swiss Food Composition Database V 7.1 (01.07.2026), generated at build-prep time from
 * the official Excel exports at naehrwertdaten.ch (downloads page, July 2026 files:
 * Schweizer_Nahrwertdatenbank.xlsx, Swiss_food_composition_database.xlsx,
 * Base_de_donnees_suisse_des_valeurs_nutritives.xlsx,
 * Banca_dati_svizzera_dei_valori_nutritivi.xlsx). Generic foods (1,216) plus branded foods (30)
 * = 1,246 entries. Values per 100 g edible portion. Free use with source acknowledgement:
 * Source: Swiss Food Composition Database V7.1, FSVO/BLV, naehrwertdaten.ch.
 *
 * Food lines: id|nameDe|nameEn|nameFr|nameIt|categoryIndex|carbsTenths|fatTenths|proteinTenths|energyKj
 * ("Sp."/"tr." trace values and "<x" bounds are stored as 0 / half the bound.)
 * Category lines: category/subCategory, index-aligned across the four languages.
 */

internal val blvCategoriesDe: List<String> = listOf(
    """Fleisch und Innereien/Kalb
Fleisch und Innereien/Lamm, Schaf
Fleisch und Innereien/Rind
Fleisch und Innereien/Schwein
Fleisch und Innereien/Wild
Fleisch und Innereien/Sonstige Tierarten
Fleisch und Innereien/Geflügel
Alkoholfreie Getränke/Mineralwasser
Alkoholfreie Getränke/Trinkwasser
Fette und Öle/Fette
Milch und Milchprodukte/Joghurt und Sauermilch
Milch und Milchprodukte/Milch
Fette und Öle/Rahm
Milch und Milchprodukte/Frischkäse und Quark
Pflanzliche Proteinlieferanten und Alternativen zu tierischen Produkten/Pflanzliche Getränke
Fisch/Meeresfische
Süssigkeiten/Schokolade und Kakaoerzeugnisse
Brote, Flocken und Frühstückscerealien/Flocken, Kleie und Keime
Süssigkeiten/Sonstige süsse Backwaren
Getreideprodukte, Hülsenfrüchte und Kartoffeln/Mehle und Stärke
Fisch/Süsswasserfische
Salzige Snacks/Gesalzene Nüsse, Samen, Kerne
Nüsse, Samen und Ölfrüchte
Eier
Gemüse/Gemüse frisch
Früchte/Früchte frisch
Getreideprodukte, Hülsenfrüchte und Kartoffeln/Hülsenfrüchte
Gemüse/Kräuter
Gemüse/Pilze
Früchte/Früchte getrocknet
Fette und Öle/Öle
Getreideprodukte, Hülsenfrüchte und Kartoffeln/Reis
Getreideprodukte, Hülsenfrüchte und Kartoffeln/Sonstige Getreideprodukte
Salzige Snacks/Sonstige salzige Snacks
Getreideprodukte, Hülsenfrüchte und Kartoffeln/Mais
Gemüse/Sprossen und Keimlinge
Süssigkeiten/Zucker und Süssstoffe
Süssigkeiten/Konfitüren und süsse Brotaufstriche
Gemüse/Gemüse getrocknet
Milch und Milchprodukte/Hartkäse
Milch und Milchprodukte/Weichkäse
Gemüse/Gemüse gekocht (inkl. Konserven)
Alkoholfreie Getränke/Süssgetränke
Alkoholfreie Getränke/Süssgetränke energievermindert
Alkoholhaltige Getränke/Wein
Alkoholhaltige Getränke/Sonstige alkoholische Getränke
Alkoholhaltige Getränke/Spirituosen
Milch und Milchprodukte/Milch- und Joghurtgetränke
Milch und Milchprodukte/Käseerzeugnisse
Früchte/Fruchtsäfte;Alkoholfreie Getränke/Frucht- und Gemüsesäfte
Alkoholfreie Getränke/Frucht- und Gemüsesäfte;Gemüse/Gemüsesäfte
Alkoholfreie Getränke/Sirup
Alkoholfreie Getränke/Süssgetränke;Alkoholfreie Getränke/Frucht- und Gemüsesäfte
Früchte/Früchte gekocht (inkl. Konserven)
Verschiedenes/Salz, Gewürze und Aromen
Verschiedenes/Saucen
Gerichte/Eintöpfe und Suppen
Fleisch- und Wurstwaren/Kochwurstware
Fleisch- und Wurstwaren/Rohwurstware
Süssigkeiten/Glacen auf Milchbasis
Fette und Öle/Öle;Fette und Öle/Fette
Verschiedenes/Aufstriche
Fisch/Meeresfrüchte, Krusten- und Schalentiere
Verschiedenes/Hefe;Verschiedenes/Backzutaten
Fisch/Fischerzeugnisse
Fette und Öle/Mayonnaisen
Fleisch- und Wurstwaren/Brühwurstware
Gerichte/Sonstige salzige/rezente Gerichte
Getreideprodukte, Hülsenfrüchte und Kartoffeln/Teigwaren
Brote, Flocken und Frühstückscerealien/Knäckebrote, Zwieback, Crackers und Waffeln
Alkoholfreie Getränke/Tee
Alkoholfreie Getränke/Süssgetränke;Alkoholfreie Getränke/Tee
Süssigkeiten/Cremen und Pudding
Getreideprodukte, Hülsenfrüchte und Kartoffeln/Kartoffeln und andere stärkereiche Knollen
Alkoholhaltige Getränke/Bier
Brote, Flocken und Frühstückscerealien/Brote und Brotwaren
Speziallebensmittel/Supplemente;Verschiedenes/Hefe
Süssigkeiten/Guetzli
Süssigkeiten/Sonstige Süssigkeiten
Süssigkeiten/Kuchen, Torten und Cake
Süssigkeiten/Glacen auf Wasserbasis
Getreideprodukte, Hülsenfrüchte und Kartoffeln/Teige
Salzige Snacks/Blätterteiggebäcke
Salzige Snacks/Chips
Brote, Flocken und Frühstückscerealien/Müeslimischungen und Frühstückscerealien
Salzige Snacks/Salzsticks und Bretzel
Süssigkeiten/Bonbons, Frucht- und Kaugummi
Alkoholfreie Getränke/Kaffee
Fisch/Süsswasserfische;Fisch/Meeresfische
Fleisch und Innereien
Milch und Milchprodukte/Milch- und Joghurtgetränke;Alkoholfreie Getränke/Kaffee
Alkoholfreie Getränke/Frucht- und Gemüsesäfte
Gerichte/Müesli und Brei
Fette und Öle/Salatsaucen
Süssigkeiten/Kuchen, Torten und Cake;Gerichte/Kuchen und Gratins
Gerichte/Sonstige süsse Gerichte
Gerichte/Salate
Gerichte/Kuchen und Gratins
Gerichte/Sandwiches
Gerichte/Italienische Gerichte
Gerichte/Asiatische Gerichte
Fleisch und Innereien/Kalb;Fleisch und Innereien/Rind
Verschiedenes/Gelier- und Bindemittel
Fisch
Pflanzliche Proteinlieferanten und Alternativen zu tierischen Produkten/Pflanzliche Proteinlieferanten
Salzige Snacks/Blätterteiggebäcke;Gerichte/Sonstige salzige/rezente Gerichte
Süssigkeiten/Riegel
Pflanzliche Proteinlieferanten und Alternativen zu tierischen Produkten/Alternativen zu Milchprodukten
Gerichte/Fast Food
Früchte/Fruchtsäfte
Alkoholfreie Getränke/Sonstige Getränke
Alkoholfreie Getränke/Malzextrakthaltige Getränke;Milch und Milchprodukte/Milch- und Joghurtgetränke
Gerichte/Orientalische Gerichte
Pflanzliche Proteinlieferanten und Alternativen zu tierischen Produkten/Alternativen zu Fleisch, Fleischwaren, Fisch oder Ei
Gemüse/Gemüse tiefgekühlt
Alkoholfreie Getränke/Kakaogetränke;Milch und Milchprodukte/Milch- und Joghurtgetränke"""
)

internal val blvCategoriesEn: List<String> = listOf(
    """Meat and offal/Veal
Meat and offal/Lamb, mutton
Meat and offal/Beef
Meat and offal/Pork
Meat and offal/Game
Meat and offal/Other animal species
Meat and offal/Poultry
Non-alcoholic beverages/Mineral water
Non-alcoholic beverages/Drinking water
Fats and oils/Fats
Milk and dairy products/Yogurt and curdled milk
Milk and dairy products/Milk
Fats and oils/Cream
Milk and dairy products/Fresh cheese and curds
Plant based protein foods and alternaives to animal products/Plant based drinks
Fish/Sea fish
Sweets/Chocolate and cocoa products
Bread, flakes and breakfast cereals/Flakes, bran and germs
Sweets/Other sweet pastries
Cereal products, pulses and potatoes/Flour and starch
Fish/Fresh water fish
Savoury snacks/Salted nuts, seeds and kernels
Nuts, seeds and oleaginous fruit
Eggs
Vegetables/Fresh vegetables
Fruit/Fresh fruit
Cereal products, pulses and potatoes/Pulses
Vegetables/Herbs
Vegetables/Mushrooms
Fruit/Dried fruit
Fats and oils/Oils
Cereal products, pulses and potatoes/Rice
Cereal products, pulses and potatoes/Other cereal products
Savoury snacks/Other savoury snacks
Cereal products, pulses and potatoes/Corn
Vegetables/Sprouts and shoots
Sweets/Sugar and sweeteners
Sweets/Jams and sweet sandwich spreads
Vegetables/Dried vegetables
Milk and dairy products/Hard cheese
Milk and dairy products/Soft cheese
Vegetables/Cooked vegetables (incl. cans)
Non-alcoholic beverages/Soft drinks
Non-alcoholic beverages/Soft drinks energy reduced
Alcoholic beverages/Wine
Alcoholic beverages/Other alcoholic beverages
Alcoholic beverages/Spirits
Milk and dairy products/Milk and yoghurt beverages
Milk and dairy products/Cheese products
Fruit/Fruit juices;Non-alcoholic beverages/Fruit and vegetable juices
Non-alcoholic beverages/Fruit and vegetable juices;Vegetables/Vegetable juices
Non-alcoholic beverages/Cordial
Non-alcoholic beverages/Soft drinks;Non-alcoholic beverages/Fruit and vegetable juices
Fruit/Cooked fruit (incl. cans)
Various/Salt, spices and flavours
Various/Sauces
Prepared dishes/Stews and soups
Sausages and cold meats/Cooked sausage products
Sausages and cold meats/Raw sausage products
Sweets/Milk based ice cream
Fats and oils/Oils;Fats and oils/Fats
Various/Spreads
Fish/Seafood, crustaceans and shellfish
Various/Yeast;Various/Baking ingredients
Fish/Fish products
Fats and oils/Mayonnaise
Sausages and cold meats/Boiled sausage products
Prepared dishes/Other savoury dishes
Cereal products, pulses and potatoes/Pasta
Bread, flakes and breakfast cereals/Crispbreads, rusks, crackers and wafers
Non-alcoholic beverages/Tea
Non-alcoholic beverages/Soft drinks;Non-alcoholic beverages/Tea
Sweets/Creams and puddings
Cereal products, pulses and potatoes/Potatoes and other starchy tubers
Alcoholic beverages/Beer
Bread, flakes and breakfast cereals/Bread and bread products
Special foods/Supplements;Various/Yeast
Sweets/Cookies/Biscuits
Sweets/Other sweets
Sweets/Cakes and tarts
Sweets/Water based ice cream
Cereal products, pulses and potatoes/Dough
Savoury snacks/Puff pastry snacks
Savoury snacks/Chips/Crisps
Bread, flakes and breakfast cereals/Muesli mixes and breakfast cereals
Savoury snacks/Salt sticks and pretzels
Sweets/Candies, fruits gums and chewing gum
Non-alcoholic beverages/Coffee
Fish/Fresh water fish;Fish/Sea fish
Meat and offal
Milk and dairy products/Milk and yoghurt beverages;Non-alcoholic beverages/Coffee
Non-alcoholic beverages/Fruit and vegetable juices
Prepared dishes/Muesli and pudding
Fats and oils/Salad dressings
Sweets/Cakes and tarts;Prepared dishes/Cakes, pies and gratins
Prepared dishes/Other sweet dishes
Prepared dishes/Salads
Prepared dishes/Cakes, pies and gratins
Prepared dishes/Sandwiches
Prepared dishes/Italian dishes
Prepared dishes/Asian dishes
Meat and offal/Veal;Meat and offal/Beef
Various/Gelling and binding agents
Fish
Plant based protein foods and alternaives to animal products/Plant based protein foods
Savoury snacks/Puff pastry snacks;Prepared dishes/Other savoury dishes
Sweets/Bars
Plant based protein foods and alternaives to animal products/Other dairy substitutes
Prepared dishes/Fast Food
Fruit/Fruit juices
Non-alcoholic beverages/Other beverages
Non-alcoholic beverages/Beverages based on malt extract;Milk and dairy products/Milk and yoghurt beverages
Prepared dishes/Oriental dishes
Plant based protein foods and alternaives to animal products/Substitutes for meat, meat products, fish or egg
Vegetables/Frozen vegetables
Non-alcoholic beverages/Cocoa beverages;Milk and dairy products/Milk and yoghurt beverages"""
)

internal val blvCategoriesFr: List<String> = listOf(
    """Viande et abats/Veau
Viande et abats/Agneau, mouton
Viande et abats/Bœuf
Viande et abats/Porc
Viande et abats/Gibier
Viande et abats/Autres espèces animales
Viande et abats/Volaille
Boissons sans alcool/Eau minérale
Boissons sans alcool/Eau potable
Graisses et huiles/Graisses
Lait et produits laitiers/Yogourt et lait acidulé
Lait et produits laitiers/Lait
Graisses et huiles/Crème
Lait et produits laitiers/Fromage frais et séré
Aliments protéiques végétaux et substituts de produits d'origine animale/Boisson végétales
Poisson/Poissons de mer
Sucreries/Chocolat et produits chocolatés
Pains, flocons et céréales pour le petit-déjeuner/Flocons, son et germes
Sucreries/Autres articles de pâtisserie
Produits céréaliers, légumineuses et pommes de terre/Farines et amidon
Poisson/Poissons d'eau douce
Snacks salés/Noix et graines salées
Noix, graines et produits oléagineux
Œufs
Légumes/Légumes frais
Fruits/Fruits frais
Produits céréaliers, légumineuses et pommes de terre/Légumineuses
Légumes/Herbes aromatiques
Légumes/Champignons
Fruits/Fruits secs
Graisses et huiles/Huiles
Produits céréaliers, légumineuses et pommes de terre/Riz
Produits céréaliers, légumineuses et pommes de terre/Autres produits céréaliers
Snacks salés/Autres snacks salés
Produits céréaliers, légumineuses et pommes de terre/Maïs
Légumes/Pousses et germes
Sucreries/Sucres et édulcorants
Sucreries/Confitures et produits à tartiner sucrés
Légumes/Légumes secs
Lait et produits laitiers/Fromage à pâte dure
Lait et produits laitiers/Fromage à pâte molle
Légumes/Légumes cuits (conserves comprises)
Boissons sans alcool/Boissons sucrées
Boissons sans alcool/Boissons à teneur reduite en sucre
Boissons alcoolisées/Vin
Boissons alcoolisées/Autres boissons alcoolisées
Boissons alcoolisées/Spiritueux
Lait et produits laitiers/Boissons lactées et yogourts à boire
Lait et produits laitiers/Produits à base de fromage
Fruits/Jus de fruits;Boissons sans alcool/Jus de fruits et de légumes
Boissons sans alcool/Jus de fruits et de légumes;Légumes/Jus de légumes
Boissons sans alcool/Sirop
Boissons sans alcool/Boissons sucrées;Boissons sans alcool/Jus de fruits et de légumes
Fruits/Fruits cuits (conserves comprises)
Divers/Sel, épices et arômes
Divers/Sauces
Plats/Potages et soupes
Produits carnés et charcuterie/Produits de charcuterie cuits
Produits carnés et charcuterie/Produits de charcuterie crus
Sucreries/Glaces à base de lait
Graisses et huiles/Huiles;Graisses et huiles/Graisses
Divers/Pâtes à tartiner
Poisson/Fruits de mer et crustacés
Divers/Levure;Divers/Ingrédients de boulangerie-pâtisserie
Poisson/Produits à base de poisson
Graisses et huiles/Mayonnaises
Produits carnés et charcuterie/Produits de charcuterie bouillis
Plats/Autres plats salés/épicés
Produits céréaliers, légumineuses et pommes de terre/Pâtes alimentaires
Pains, flocons et céréales pour le petit-déjeuner/Pains croustillants, biscottes, crackers et galettes
Boissons sans alcool/Thé
Boissons sans alcool/Boissons sucrées;Boissons sans alcool/Thé
Sucreries/Crèmes et pouding
Produits céréaliers, légumineuses et pommes de terre/Pommes de terre et autres tubercules riches en amidon
Boissons alcoolisées/Bière
Pains, flocons et céréales pour le petit-déjeuner/Pains et produits de boulangerie
Denrées alimentaires spéciales/Suppléments;Divers/Levure
Sucreries/Biscuits
Sucreries/Autres sucreries
Sucreries/Gâteaux, tourtes et cakes
Sucreries/Glaces à base d'eau
Produits céréaliers, légumineuses et pommes de terre/Pâtes
Snacks salés/Produits en pâte feuilletée
Snacks salés/Chips
Pains, flocons et céréales pour le petit-déjeuner/Mélanges de müesli et céréales pour petit-déjeuner
Snacks salés/Sticks salés et bretzels
Sucreries/Bonbons, bonbons gélifiés aux fruits et chewing-gums
Boissons sans alcool/Café
Poisson/Poissons d'eau douce;Poisson/Poissons de mer
Viande et abats
Lait et produits laitiers/Boissons lactées et yogourts à boire;Boissons sans alcool/Café
Boissons sans alcool/Jus de fruits et de légumes
Plats/Müesli et bouillie
Graisses et huiles/Sauces à salade
Sucreries/Gâteaux, tourtes et cakes;Plats/Tartes sucrées et salées et gratins
Plats/Autres plats sucrés
Plats/Salades
Plats/Tartes sucrées et salées et gratins
Plats/Sandwich
Plats/Plats italiens
Plats/Plats asiatiques
Viande et abats/Veau;Viande et abats/Bœuf
Divers/Gélifiants et liants
Poisson
Aliments protéiques végétaux et substituts de produits d'origine animale/Aliments protéiques végétaux
Snacks salés/Produits en pâte feuilletée;Plats/Autres plats salés/épicés
Sucreries/Barres
Aliments protéiques végétaux et substituts de produits d'origine animale/Autres substituts de produits laitiers
Plats/Fast Food
Fruits/Jus de fruits
Boissons sans alcool/Autres boissons
Boissons sans alcool/Boissons à base d'extrait de malt;Lait et produits laitiers/Boissons lactées et yogourts à boire
Plats/Plats orientaux
Aliments protéiques végétaux et substituts de produits d'origine animale/Substituts de viande, charcuterie, poisson ou oeuf
Légumes/Légumes surgelés
Boissons sans alcool/Boissons chocolatées;Lait et produits laitiers/Boissons lactées et yogourts à boire"""
)

internal val blvCategoriesIt: List<String> = listOf(
    """Carne e frattaglie/Vitello
Carne e frattaglie/Agnello, pecora
Carne e frattaglie/Manzo
Carne e frattaglie/Maiale
Carne e frattaglie/Selvaggina
Carne e frattaglie/Altre specie animali
Carne e frattaglie/Pollame
Bevande analcoliche/Acqua minerale
Bevande analcoliche/Acqua potabile
Grassi e oli/Grassi
Latte e prodotti di latte/Yogurt e latte acidulato
Latte e prodotti di latte/Latte
Grassi e oli/Panna
Latte e prodotti di latte/Formaggio fresco e quark
Alimenti proteici a base vegetale e alternative ai prodotti animali/Bevande a base vegetale
Pesce/Pesci di mare
Dolciumi/Cioccolato e prodotti a base di cacao
Pane, fiocchi e cereali per la prima colazione/Fiocchi, crusca e germi
Dolciumi/Altre pasticceri dolci
Prodotti a base di cereali, legumi e patate/Farine e amidi
Pesce/Pesci d’acqua dolce
Snack salati/Noci e semi salati
Noci, semi e frutti oleosi
Uova
Verdure/Verdure fresche
Frutta/Frutta fresca
Prodotti a base di cereali, legumi e patate/Legumi
Verdure/Erbe aromatiche
Verdure/Funghi
Frutta/Frutta secca
Grassi e oli/Oli
Prodotti a base di cereali, legumi e patate/Riso
Prodotti a base di cereali, legumi e patate/Altri prodotti a base di cereali
Snack salati/Altri snack salati
Prodotti a base di cereali, legumi e patate/Mais
Verdure/Germogli e piantine
Dolciumi/Zuccheri ed edulcoranti
Dolciumi/Confettura e prodotti dolci da spalmare sul pane
Verdure/Verdure secche
Latte e prodotti di latte/Formaggio a pasta dura
Latte e prodotti di latte/Formaggio a pasta molle
Verdure/Verdure cotte (incl. conserve)
Bevande analcoliche/Bevande zuccherate
Bevande analcoliche/Bevande a ridotto contenuto calorico
Bevande alcoliche/Vino
Bevande alcoliche/Altre bevande alcoliche
Bevande alcoliche/Spiritosi
Latte e prodotti di latte/Bevande a base di latte e yogurt
Latte e prodotti di latte/Prodotti di formaggio
Frutta/Succhi di frutta;Bevande analcoliche/Succhi di frutta e di verdura
Bevande analcoliche/Succhi di frutta e di verdura;Verdure/Succhi di verdure
Bevande analcoliche/Sciroppo
Bevande analcoliche/Bevande zuccherate;Bevande analcoliche/Succhi di frutta e di verdura
Frutta/Frutta cotta (incl. conserve)
Diversi/Sale, spezie e aromi
Diversi/Salse
Cibi/Brodi e zuppe
Prodotti carnei e insaccati/Insaccati cotti
Prodotti carnei e insaccati/Insaccati crudi
Dolciumi/Gelati a base di latte
Grassi e oli/Oli;Grassi e oli/Grassi
Diversi/Prodotti da spalmare
Pesce/Frutti di mare e crostacei
Diversi/Lievito;Diversi/Ingredienti per prodotti da forno
Pesce/Prodotti della pesca
Grassi e oli/Maionese
Prodotti carnei e insaccati/Salsicce scottate
Cibi/Altri cibi salati/saporiti
Prodotti a base di cereali, legumi e patate/Pasta
Pane, fiocchi e cereali per la prima colazione/Pane croccante, fette biscottate, cracker e gallette
Bevande analcoliche/Tè
Bevande analcoliche/Bevande zuccherate;Bevande analcoliche/Tè
Dolciumi/Creme e budini
Prodotti a base di cereali, legumi e patate/Patate e altri tuberi amidacei
Bevande alcoliche/Birra
Pane, fiocchi e cereali per la prima colazione/Pane e prodotti di panetteria
Alimenti speciali/Supplementi;Diversi/Lievito
Dolciumi/Biscotti
Dolciumi/Altri dolciumi
Dolciumi/Dolci, torte e cake
Dolciumi/Gelati a base di acqua
Prodotti a base di cereali, legumi e patate/Paste
Snack salati/Prodotti di pasta sfoglia
Snack salati/Patatine
Pane, fiocchi e cereali per la prima colazione/Mix di muesli e cereali per la prima colazione
Snack salati/Bastonicini salati e brezel
Dolciumi/Caramelle e gomme da masticare
Bevande analcoliche/Caffè
Pesce/Pesci d’acqua dolce;Pesce/Pesci di mare
Carne e frattaglie
Latte e prodotti di latte/Bevande a base di latte e yogurt;Bevande analcoliche/Caffè
Bevande analcoliche/Succhi di frutta e di verdura
Cibi/Muesli e pappa
Grassi e oli/Salse per insalate
Dolciumi/Dolci, torte e cake;Cibi/Torte dolci e salate e gratin
Cibi/Altri cibi dolci
Cibi/Insalate
Cibi/Torte dolci e salate e gratin
Cibi/Sandwich
Cibi/Cibi italiani
Cibi/Cibi asiatici
Carne e frattaglie/Vitello;Carne e frattaglie/Manzo
Diversi/Gelificanti e leganti
Pesce
Alimenti proteici a base vegetale e alternative ai prodotti animali/Alimenti proteici a base vegetale
Snack salati/Prodotti di pasta sfoglia;Cibi/Altri cibi salati/saporiti
Dolciumi/Barrette
Alimenti proteici a base vegetale e alternative ai prodotti animali/Altri sostituti del latte
Cibi/Fast Food
Frutta/Succhi di frutta
Bevande analcoliche/Altre bevande
Bevande analcoliche/Bevande a base d'estratto di malto;Latte e prodotti di latte/Bevande a base di latte e yogurt
Cibi/Cibi orientali
Alimenti proteici a base vegetale e alternative ai prodotti animali/Sostituti della carne, prodotti a base di carne, pesce o uova
Verdure/Verdure surgelate
Bevande analcoliche/Bevande al cacao;Latte e prodotti di latte/Bevande a base di latte e yogurt"""
)

internal val blvFoodChunks: List<String> = listOf(
    """1|Kalb, Brust, roh|Veal, breast, raw|Veau, poitrine, crue|Vitello, petto, crudo|0|0|145|183|848
2|Kalb, Kotelett, roh|Veal, chop, raw|Veau, côtelette, crue|Vitello, costoletta, cruda|0|0|87|207|674
3|Kalb, Nierstück, Steak, roh|Veal, filet, steak, raw|Veau, filet, steak, cru|Vitello, bistecca, cruda|0|0|24|228|476
4|Lamm, Gigot, roh (Schweiz, Neuseeland)|Lamb (sheep), leg, raw (Switzerland, New Zealand)|Agneau, gigot, cru (Suisse, Nouvelle-Zélande)|Agnello, cosciotto (Svizzera, Nuova Zelanda), crudo|1|0|82|202|647
5|Lamm, Kotelett, roh (Schweiz)|Lamb (sheep), cutlet, raw (Switzerland)|Agneau, côtelette, crue (Suisse)|Agnello, costoletta, cruda|1|0|109|202|747
6|Rind, Gehacktes, mager, roh|Beef, minced, lean, raw|Boeuf, haché, maigre, cru|Manzo, carne macinata, magra, cruda|2|0|75|216|645
7|Schwein, Gehacktes, roh|Pork, minced, raw|Porc, haché, cru|Maiale, carne macinata, cruda|3|0|85|205|663
8|Schwein, Kotelett, roh|Pork, chop, raw|Porc, côtelette, crue|Maiale, cotoletta, cruda|3|0|104|214|749
9|Schwein, Voressen, roh|Pork, ragout, raw|Porc, ragoût, cru|Maiale, spezzatino, crudo|3|0|57|209|566
10|Kalb, Leber, roh|Veal, liver, raw|Veau, foie, cru|Vitello, fegato, crudo|0|46|34|196|537
11|Kalb, Gehacktes, roh|Veal, minced, raw|Veau, haché, cru|Vitello, macinato, crudo|0|0|26|205|443
12|Hirsch, Entrecôte, roh|Deer, entrecôte, raw|Cerf, entrecôte, crue|Cervo, entrecôte, crudo|4|0|21|231|470
13|Kalb, Geschnetzeltes, roh|Veal, chopped, raw|Veau, émincé, cru|Vitello, sminuzzato, crudo|0|0|11|220|415
14|Kalb, Runder Mocken, roh|Veal, eye of round, raw|Veau, pièce ronde, tranche, crue|Vitello, girello, cruda|0|0|18|219|439
15|Kalb, Voressen, roh|Veal, ragout, raw|Veau, ragoût, cru|Vitello, spezzatino, crudo|0|0|24|200|429
16|Kaninchen, Filet, roh|Hare, filet, raw|Lapin, filet, cru|Coniglio, filetto, crudo|5|0|15|243|469
17|Lamm, Nierstück, roh (Australien, Neuseeland)|Lamb (sheep), filet, raw (Australia, New Zealand)|Agneau, filet, cru (Australie, Nouvelle-Zélande)|Agnello, lombata, cruda (Australia, Nuova Zelanda)|1|0|33|218|493
18|Lamm, Racks, roh (Australien, Neuseeland)|Lamb (sheep), racks, raw (Australia, New Zealand)|Agneau, rack, cru (Australie, Nouvelle-Zélande)|Agnello, carré, crudo (Australia, Nuova Zelanda)|1|0|83|203|652
19|Lamm, Voressen, roh (Schweiz)|Lamb, ragout, raw (Switzerland)|Agneau, ragoût, cru (Suisse)|Agnello, spezzatino, crudo (Svizzera)|1|0|84|196|644
20|Poulet, Brust, mit Haut, roh|Chicken, breast, with skin, raw|Poulet, poitrine, avec peau, crue|Pollo, petto con pelle, crudo|6|0|65|233|637
22|Poulet, Brust, ohne Haut, roh|Chicken, breast, without skin, raw|Poulet, poitrine, sans peau, crue|Pollo, petto senza pelle, crudo|6|0|10|246|455
24|Poulet, Schenkel, mit Haut, roh|Chicken, leg, with skin, raw|Poulet, cuisse, avec peau, crue|Pollo, coscia con pelle, cruda|6|0|102|179|682
26|Poulet, Schenkel, ohne Haut, roh|Chicken, leg, without skin, raw|Poulet, cuisse, sans peau, crue|Pollo, coscia senza pelle, cruda|6|0|62|197|564
28|Reh, Ragout, roh|Roe (deer), ragout, raw|Chevreuil, ragoût (civet), cru|Capriolo, spezzatino, crudo|4|0|19|220|444
29|Reh, Schnitzel, roh|Roe (deer), schnitzel, raw|Chevreuil, escalope, crue|Scaloppina di capriolo, cruda|4|0|17|225|445
30|Rind, Entrecôte, roh|Beef, entrecôte, steak, raw|Boeuf, entrecôte, crue|Manzo, entrecôte, crudo|2|0|45|232|561
32|Rind, Hohrücken, roh|Beef, prime rib, raw|Boeuf, entrecôte parisienne, crue|Manzo, bistecca, cruda|2|0|90|211|692
34|Rind, Runder Mocken, roh|Beef, eye of round, raw|Boeuf, pièce ronde, tranche, crue|Manzo, girello, crudo|2|0|18|224|447
35|Rind, Siedfleisch, durchzogen,  roh|Beef, boiling meat, with fat, raw|Boeuf, bouilli, entremêlé, cru|Manzo, per bollito, misto, crudo|2|0|166|195|946
36|Rind, Siedfleisch, mager, roh|Beef, boiling meat, lean, raw|Boeuf, bouilli, maigre, cru|Manzo, per bollito, magro, crudo|2|0|55|207|555
37|Rind, Geschnetzeltes, roh|Beef, chopped, raw|Boeuf, émincé, cru|Manzo, sminuzzato, crudo|2|0|15|222|433
38|Rind, Voressen, roh|Beef, ragout, raw|Boeuf, ragoût, cru|Manzo, spezzatino, crudo|2|0|13|212|409
39|Schwein, Brustspitz, roh|Pork, spare ribs, raw|Porc, fricassée, crue|Maiale, costine, crude|3|0|186|179|993
40|Schwein, Geschnetzeltes, roh|Pork, chopped, raw|Porc, émincé, cru|Maiale, sminuzzato, crudo|3|0|54|213|562
41|Schwein, Hals, Steak, roh|Pork, throat, raw|Porc, cou, steak, cru|Maiale, bistecca di collo, crudo|3|0|141|189|843
42|Schwein, Nierstück, roh|Pork, loin, raw|Porc, filet, cru|Maiale, lonza, cruda|3|0|51|229|578
43|Schwein, Runder Mocken, roh|Pork, eye of round, raw|Porc, pièce ronde, tranche, crue|Maiale, girello, crudo|3|0|49|206|532
45|Mineralwasser Valser Classic/Naturelle (St. Petersquelle)|Mineral water, Valser Classic/Naturelle (St. Petersquelle)|Eau minérale Valser Classic/Naturelle (St. Petersquelle)|Acqua minerale Valser Classic/Naturelle (St. Petersquelle)|7|0|0|0|0
47|Trinkwasser (Mittelwert Schweiz)|Drinking water (average Switzerland)|Eau potable (en moyenne en Suisse)|Acqua potabile (valori medi in Svizzera)|8|0|0|0|0
48|Mineralwasser Eptinger|Mineral water, Eptinger|Eau minérale Eptinger|Acqua minerale Eptinger|7|0|0|0|0
49|Vorzugsbutter|Butter of choice|Beurre de choix|Burro speciale|9|7|823|7|3070
50|Bratbutter|Butter, clarified|Beurre à rôtir|Burro per arrostire|9|0|983|1|3640
51|Kochbutter|Cooking butter|Beurre de cuisine|Burro da cucina|9|7|822|5|3060
52|Joghurt, nature|Yogurt natural|Yogourt, nature|Yogurt, naturale|10|45|36|39|277
53|Joghurt, Erdbeer|Yogurt, strawberry|Yogourt aux fraises|Yogurt, alla fragola|10|152|27|34|424
54|Joghurt, Schokolade|Yogurt, chocolate|Yogourt au chocolat|Yogurt, al cioccolato|10|169|39|39|505
55|Joghurt, Haselnuss|Yogurt, hazelnut|Yogourt aux noisettes|Yogurt, alle nocciole|10|150|46|38|497
56|Joghurt, Vanille|Yogurt, vanilla|Yogourt à la vanille|Yogurt, alla vaniglia|10|140|30|37|413
57|Joghurt, Mokka|Yogurt, mocca|Yogourt au café|Yogurt, al caffè|10|141|31|37|417""",
    """58|Joghurt Bifidus, nature|Yogurt Bifidus, plain|Yogourt bifidus, nature|Yogurt bifidus, naturale|10|45|36|40|276
59|Teilentrahmte Milch, pasteurisiert|Milk partially skimmed, pasteurized|Lait partiellement écrémé, pasteurisé|Latte parzialmente scremato, pastorizzato|11|47|28|31|236
60|Käsereibutter|Butter, cheese dairy|Beurre de fromagerie|Burro del caseificio|9|6|825|4|3070
61|Teilentrahmte Milch, UHT|Milk partially skimmed, UHT|Lait partiellement écrémé, UHT|Latte parzialmente scremato, UHT|11|46|28|33|238
62|Vollmilch, pasteurisiert|Whole milk, pasteurized|Lait entier, pasteurisé|Latte intero, pastorizzato|11|47|40|32|282
63|Vollmilch, UHT|Whole milk, UHT|Lait entier, UHT|Latte intero, UHT|11|46|41|32|284
64|Magermilch, UHT|Cow milk, skimmed, UHT|Lait écrémé, UHT|Latte scremato, UHT|11|47|1|33|139
65|Vollrahm, pasteurisiert|Cream, 35% fat, pasteurized|Crème entière, pasteurisée|Panna intera, pastorizzata|12|31|348|20|1370
66|Vollrahm, UHT|Cream, 35% fat, UHT|Crème entière, UHT|Panna intera, UHT|12|31|349|20|1380
67|Halbrahm, pasteurisiert|Cream, pasteurized, 25% fat|Demi-crème, pasteurisée|Panna semigrassa, pastorizzata|12|33|279|23|1130
68|Halbrahm, UHT|Cream, UHT|Demi-crème, UHT|Panna semigrassa, UHT|12|37|251|25|1030
69|Kaffeerahm|Coffee cream UHT|Crème à café UHT|Panna da caffè UHT|12|38|150|26|664
70|Quark, nature, Rahm|Curds min. 40% fidm|Séré, nature, à la crème|Quark, naturale, alla panna|13|37|156|69|758
71|Quark, nature, mager|Curds with at most 10% fidm|Séré, nature, maigre|Quark, naturale, magro|13|42|2|106|257
72|Sojagetränk, nature|Soya drink, plain|Boisson à base de soja, nature|Bevanda a base di soia, naturale|14|15|21|36|168
73|Mineralwasser Aproz (Aproz)|Mineral water, Aproz (Aproz)|Eau minérale Aproz (Aproz)|Acqua minerale Aproz (Aproz)|7|0|0|0|0
82|Mozzarella|Mozzarella|Mozzarella|Mozzarella|13|7|195|195|1060
99|Joghurt, Mokka, Bio|Yogurt, mocca, organic|Yogourt au café, bio|Yogurt, al caffè bio|10|131|33|34|401
104|Mineralwasser Aquella (Bouillets)|Mineral water, Aquella (Bouillets)|Eau minérale Aquella (Bouillets)|Acqua minerale Aquella (Bouillets)|7|0|0|0|0
191|Halbfettbutter|Butter, 40% fat|Beurre mi-gras|Burro semigrasso|9|35|398|48|1610
193|Lachs, geräuchert|Salmon, smoked|Saumon fumé|Salmone, affumicato|15|0|89|232|724
194|Lachs, Zucht, roh|Salmon, cultured, raw|Saumon d'élevage, cru|Salmone d'allevamento, crudo|15|0|159|199|927
195|Milchschokolade|Milk chocolate|Chocolat au lait|Cioccolato al latte|16|569|311|65|2240
196|Schokolade, dunkel (bitter)|Chocolate, dark|Chocolat noir|Cioccolato, nero (amaro)|16|534|318|57|2240
197|Schokolade, weiss|Chocolate, white|Chocolat blanc|Cioccolato, bianco|16|558|352|67|2370
198|Haferflocken|Oat flakes|Avoine, flocons|Fiocchi di avena|17|595|75|135|1600
202|Panettone|Panettone|Panettone|Panettone|18|565|107|64|1490
203|Weizenmehl, Ruch, Typ 1100|Wheat flour, high ash, type 1100|Farine de blé (farine bise), type 1100|Farina di frumento (farina bigia) tipo 1100|19|646|17|135|1440
204|Weizenmehl (Backmehl), Typ 550|Wheat flour, bakery, type 550|Farine de blé (farine blanche), type 550|Farina di frumento (farina bianca) tipo 550|19|695|13|120|1460
205|Weizenmehl, weiss, Typ 400|Wheat flour, white, type 400|Farine de blé (farine fleur), type 400|Farina di frumento (farina bianca) tipo 400|19|710|11|115|1470
206|Weizenmehl, Vollkorn, Typ 1700|Wheat flour, wholemeal, type 1700|Farine de blé, complète, type 1700|Farina di frumento (farina integrale) tipo 1700|19|610|20|135|1430
207|Weizenmehl, halbweiss, Typ 720|Wheat flour, semi white, type 720|Farine de blé (farine mi-blanche), type 720|Farina di frumento (farina semibianca) tipo 720|19|662|15|130|1440
208|Margarine, ohne Butter, 70 - 80 % Fett|Margarine, without butter, 70 - 80 % Fett|Margarine, sans beurre, 70 - 80 % de matière grasse|Margarina, senza burro, 70 - 80 % di grasso|9|2|770|3|2860
209|Margarine, 35 - 40 % Fett|Margarine, 35 - 40 % fat|Margarine, 35 - 40 % de matière grasse|Margarina, 35 - 40 % di grasso|9|11|390|3|1470
210|Lachs, Wildfang, roh|Salmon, wild, raw|Saumon sauvage, cru|Salmone selvatico, crudo|15|0|115|197|760
211|Felche, roh|Whitefish, raw|Corégone / Lavaret, cru|Coregone lavarello, crudo|20|0|23|192|412
269|Mandel, geröstet, gesalzen|Almond, roasted, salted|Amande, grillée, salée|Mandorle, tostate e salate|21|72|552|256|2680
270|Haselnuss|Hazelnut|Noisette|Nocciole|22|101|595|164|2730
271|Baumnuss|Walnut|Noix|Noci|22|69|673|157|2930
272|Edelkastanie, roh|Chestnut, raw|Châtaigne, crue|Castagna, cruda|22|365|19|29|800
273|Mandel|Almond|Amande|Mandorle|22|78|521|256|2580
274|Pistazie|Pistachio, dried|Pistache|Pistacchi|22|123|503|255|2570
275|Cashewnuss|Cashew nut|Noix de cajou|Anacardi|22|232|481|215|2570
276|Kürbiskerne|Pumpkin seeds|Graine de courge|Semi di zucca|22|47|491|356|2550
277|Leinsamen|Linseed|Graine de lin|Semi di lino|22|36|422|213|2200
278|Mandel, geröstet ohne Fett, gesalzen|Almond, dry roasted, salted|Amande, grillée sans graisse, salée|Mandorle, tostate senza grasso e salate|21|101|525|254|2630
279|Paranuss|Brazil nut|Noix du Brésil|Noce del Brasile|22|42|665|170|2880
280|Sesamsamen ungeschält|Sesame seeds whole|Graine de sésame, non décortiquée|Semi di sesamo, non decorticati|22|40|538|231|2560
281|Sonnenblumenkerne|Sunflower seeds|Graine de tournesol|Semi di girasole|22|36|545|251|2570
282|Erdnuss|Peanut|Cacahuète|Arachide|22|148|491|261|2580
283|Pinienkerne|Pine nuts|Pignon de pin|Pinoli|22|130|619|165|2840
284|Kokosnuss|Coconut|Noix de coco|Noce di cocco|22|48|365|46|1580
285|Dorsch, roh|Cod, raw|Cabillaud, cru|Merluzzo bianco, crudo|15|0|6|181|329
289|Forelle, roh|Trout, raw|Truite, crue|Trota, cruda|20|0|62|177|531
290|Hühnerei, ganz, roh|Egg, raw|Oeuf de poule, entier, cru|Uovo di gallina, intero, crudo|23|3|98|126|583
348|Tomate, roh|Tomato, raw|Tomate, crue|Pomodoro, crudo|24|33|3|9|90
349|Aubergine, roh|Eggplant, raw|Aubergine, crue|Melanzana, cruda|24|24|1|11|86""",
    """350|Blumenkohl, roh|Cauliflower, raw|Chou-fleur, cru|Cavolfiore, crudo|24|21|7|18|109
351|Broccoli, roh|Broccoli, raw|Brocoli, cru|Broccoli, crudi|24|32|6|36|163
352|Fenchel, roh|Fennel, raw|Fenouil, cru|Finocchio, crudo|24|26|4|10|97
353|Bohne, grün, roh|Bean, green, raw|Haricot vert, cru|Fagiolino verde, crudo|24|41|2|19|134
354|Gurke, roh|Cucumber, raw|Concombre, cru|Cetriolo, crudo|24|18|0|7|49
355|Karotte, roh|Carrot, raw|Carotte, crue|Carota, cruda|24|76|4|6|176
356|Knoblauch, roh|Garlic, raw|Ail, cru|Aglio, crudo|24|163|5|64|451
357|Knollensellerie, roh|Celeriac, raw|Céleri-rave, cru|Sedano rapa, crudo|24|40|3|14|133
358|Lauch, roh|Leek, raw|Poireau, cru|Porro, crudo|24|40|2|20|134
359|Peperoni, grün, roh|Bell pepper, green, raw|Poivron, vert, cru|Peperone verde, crudo|24|30|3|9|92
360|Peperoni, rot, roh|Bell pepper, red, raw|Poivron, rouge, cru|Peperone rosso, crudo|24|59|1|9|133
361|Rettich, roh|Radish, raw|Radis blanc, cru|Rafano, crudo|24|39|1|10|99
362|Rhabarber, roh|Rhubarb, raw|Rhubarbe, crue|Rabarbaro, crudo|25|15|2|8|91
363|Rosenkohl, roh|Brussels sprouts, raw|Chou de Bruxelles, cru|Cavolino di Bruxelles, crudo|24|33|4|40|170
364|Rotkohl, roh|Red cabbage, raw|Chou rouge, cru|Cavolo rosso, crudo|24|43|2|11|121
365|Spinat, roh|Spinach, raw|Épinard, cru|Spinaci, crudi|24|13|6|26|104
366|Stangensellerie, roh|Celery, raw|Céleri branche, cru|Sedano, crudo|24|24|2|6|77
367|Zucchetti, roh|Zucchini, raw|Courgette, crue|Zucchina, cruda|24|18|3|12|70
368|Zwiebel, roh|Onion, raw|Oignon, cru|Cipolla, cruda|24|63|6|11|163
369|Erbse, grün, roh|Green pea, raw|Petit pois, cru|Pisello, crudo|24|113|7|69|378
370|Linse, ganz, getrocknet|Lentil, whole, dried|Lentille, entière, sèche|Lenticchie, intere, secche|26|388|15|244|1320
371|Brunnenkresse, roh|Water cress, raw|Cresson, cru|Crescione, crudo|24|19|2|17|78
372|Nüsslisalat, roh|Lamb's lettuce, raw|Mâche, crue|Formentino, crudo|24|8|2|20|74
373|Petersilie, roh|Parsley, fresh|Persil, cru|Prezzemolo, fresco|27|74|5|39|245
374|Schnittlauch, roh|Chives, fresh|Ciboulette, crue|Erba cipollina, fresca|27|19|6|30|124
375|Champignon, roh|Mushroom, raw|Champignon de Paris, cru|Champignon, crudo|28|11|3|37|107
376|Eierschwamm, roh|Chanterelle, raw|Chanterelle, crue|Gallinaccio, crudo|28|2|5|23|98
377|Ananas, roh|Pineapple, fresh|Ananas, cru|Ananas, crudo|25|117|1|5|221
378|Apfel, roh|Apple, fresh|Pomme, crue|Mela, cruda|25|116|3|3|222
379|Aprikose, roh|Apricot, raw|Abricot, cru|Albicocca, cruda|25|90|1|8|185
380|Avocado, roh|Avocado, fresh|Avocat, cru|Avocado, crudo|22|12|151|16|650
381|Banane, roh|Banana, raw|Banane, crue|Banana, cruda|25|197|2|11|381
382|Birne, roh|Pear, raw|Poire, crue|Pera, cruda|25|109|3|5|227
383|Brombeere, roh|Blackberry, fresh|Mûre, crue|Mora, cruda|25|65|7|11|198
384|Dattel, getrocknet|Date, dried|Datte, sèche|Datteri, secchi|29|647|4|24|1220
385|Erdbeere, roh|Strawberry, fresh|Fraise, crue|Fragola, cruda|25|60|4|6|158
386|Feige, roh|Fig, fresh|Figue, crue|Fico, crudo|25|135|5|12|301
387|Feige, getrocknet|Fig, dried|Figue, sèche|Fichi, secchi|29|559|12|31|1130
388|Grapefruit (weiss oder rot), roh|Grapefruit (white or red), raw|Pamplemousse (blanc ou rouge), cru|Pompelmo (bianco o rosso), crudo|25|80|2|9|164
389|Heidelbeere, roh|Blueberry, raw|Myrtille, crue|Mirtillo, crudo|25|106|2|9|215
390|Himbeere, roh|Raspberry, raw|Framboise, crue|Lampone, crudo|25|58|8|12|183
391|Johannisbeere, rot, roh|Currant, red, raw|Groseille rouge, crue|Ribes rosso, crudo|25|71|7|16|209
392|Johannisbeere, schwarz, roh|Currant, black, raw|Cassis, cru|Ribes nero, crudo|25|97|9|13|300
393|Kaki, roh|Kaki, raw|Kaki, cru|Cachi, crudo|25|160|3|9|326
394|Kirsche, roh|Cherry, raw|Cerise, crue|Ciliegie, crude|25|130|4|8|262
395|Kiwi, roh|Kiwi fruit, raw|Kiwi, cru|Kiwi, crudo|25|110|6|9|243
396|Mango, roh|Mango, fresh|Mangue, crue|Mango, crudo|25|143|6|6|289
397|Mandarine, roh|Mandarin, fresh|Mandarine, crue|Mandarino, crudo|25|92|2|8|191
398|Zitrone, roh|Lemon, fresh|Citron, cru|Limone, crudo|25|29|6|8|101
399|Zuckermelone (Honigmelone), roh|Melon, cantaloupe (sweet melon), raw|Melon, à chaire orange, cru|Melone, crudo|25|148|1|11|260
400|Stachelbeere, roh|Gooseberry, raw|Groseille à maquereau, crue|Uva spina, cruda|25|71|2|8|163
401|Pfirsich, gelb, roh|Peach, yellow, fresh|Pêche, jaune, crue|Pesca, gialla, cruda|25|89|1|8|183
402|Wassermelone, roh|Watermelon, fresh|Pastèque, crue|Anguria, cruda|25|83|2|7|165
403|Mirabelle, roh|Yellow plum, fresh|Mirabelle, crue|Mirabella (susina gialla), cruda|25|180|2|6|323
404|Nektarine, roh|Nectarine, fresh|Nectarine, crue|Pesca noce, cruda|25|113|3|10|231
405|Orange, roh|Orange, fresh|Orange, crue|Arancia, cruda|25|80|2|8|192
408|Sesamsamen, geschält|Sesame seeds, peeled|Graine de sésame, décortiquée|Semi di sesamo, decorticati|22|46|574|268|2730
410|Hühnereigelb, roh (Eidotter)|Egg yolk, raw|Jaune d'oeuf, cru|Tuorlo d'uovo, crudo|23|3|313|164|1440
411|Hühnereiweiss, roh (Eiklar)|Egg white, raw|Blanc d'oeuf, cru|Albume d'uovo, crudo|23|4|0|108|190
412|Maiskeimöl|Corn germ oil|Huile de maïs|Olio di semi di mais|30|0|1000|0|3700
413|Sardine im Öl, abgetropft|Fish product, sardine in oil, drained|Sardine à l'huile, égouttée|Sardina sott'olio, sgocciolata|15|5|116|244|852
414|Sardelle im Öl, abgetropft|Fish product, anchovy in oil, drained|Anchois à l'huile, égoutté|Acciuga sott'olio, sgocciolata|15|2|85|264|765
415|Scholle, roh|Fish, plaice, raw|Carrelet, cru|Passera di mare, cruda|15|0|19|171|360
416|Hecht, roh|Pike, raw|Brochet, cru|Luccio, crudo|20|0|8|184|342
417|Thon im Wasser, abgetropft|Tuna in water, drained|Thon au naturel, égoutté|Tonno, in salamoia, sgocciolato|15|0|10|249|460
418|Thon im Öl, abgetropft|Tuna in oil, drained|Thon à l'huile, égoutté|Tonno, sott'olio, sgocciolato|15|9|96|273|833
419|Reis parboiled, trocken|Rice parboiled, raw|Riz parboiled, sec|Riso tipo parboiled, secco|31|786|10|75|1510
420|Buchweizenmehl|Buckwheat flour|Farine de sarrasin|Farina di grano saraceno|19|654|28|120|1450""",
    """421|Buchweizen, Korn geschält|Buckwheat, grain peeled|Sarrasin, grains décortiqués|Grano saraceno, decorticato|32|624|31|131|1440
422|Hirse, Korn geschält|Millet, grain peeled|Millet, grains décortiqués|Miglio, grano decorticato|32|688|39|106|1520
423|Hartweizengriess, trocken|Durum wheat semolina|Semoule de blé dur, sèche|Semola di grano duro, secca|32|668|16|133|1470
424|Popcorn|Popcorn|Popcorn|Popcorn|33|629|42|120|1550
425|Maisgriess, trocken|Corn semolina, dried|Semoule de maïs (polenta), sèche|Semolino di mais, secco|34|738|11|88|1480
426|Maisstärke|Maize starch|Fécule de maïs|Fecola di mais|19|880|0|3|1510
427|Reis poliert, trocken|Rice polished, raw|Riz blanc, sec|Riso raffinato, secco|31|780|9|74|1490
428|Reis unpoliert, trocken|Rice unpolished (wholemeal), raw|Riz complet, sec|Riso integrale, secco|31|714|28|74|1480
429|Rollgerste|Pearl barley|Orge perlé|Orzo perlato, secco|32|640|20|91|1420
430|Weizenkeime|Wheat germ|Germe de blé|Germe di frumento|17|351|95|292|1580
431|Weizenkleie|Wheat bran, raw|Son de blé|Crusca di frumento|17|177|55|152|1120
432|Mais, roh|Sweet corn, raw|Maïs doux, cru|Mais dolce, crudo|24|126|18|32|359
433|Birne, getrocknet|Pear, dried|Poire, séchée|Pere, secche|29|597|14|23|1220
435|Apfel, geschält, getrocknet|Apple, peeled, dried|Pomme, pelée, sechée|Mele, sbucciate, secche|29|554|16|14|1120
436|Holunderbeere, schwarz, roh|Elderberry, raw|Baie de sureau noir, crue|Bacca di sambuco nero, cruda|25|74|17|25|264
437|Chinakohl, roh|Chinese cabbage, raw|Chou de Chine, cru|Cavolo cinese, crudo|24|12|2|14|60
438|Kefe, roh|Sugar pea, raw|Pois mange-tout, cru|Taccole, crude|24|64|3|38|203
439|Kichererbse, getrocknet|Chickpea, dried|Pois chiche, sec|Ceci, secchi|26|443|49|186|1420
441|Lattich, roh|Romaine lettuce (cos lettuce)|Laitue, crue|Lattuga romana, cruda|24|12|3|12|69
442|Sojabohne, getrocknet|Soybean, dried|Fève de soja, sèche|Fagioli di soia, secchi|26|87|183|382|1650
443|Spargel (weiss und grün), roh|Asparagus (white or green), raw|Asperge (blanche ou verte), crue|Asparago (bianco o verde), crudo|24|28|3|22|110
447|Chicorée, roh|Chicory, raw|Endive, crue|Insalata belga, cruda|24|28|2|11|84
448|Kopfsalat, roh|Butterhead lettuce, raw|Laitue pommée, crue|Lattuga cappuccio, cruda|24|11|4|13|65
449|Kohlrabi, roh|Kohlrabi, raw|Chou-pomme, cru|Cavolo rapa, crudo|24|37|2|19|113
450|Mangold, roh|Swiss chard, raw|Bette, crue|Bietola da coste, cruda|24|16|2|10|67
451|Rande, roh|Beetroot, raw|Betterave rouge, crue|Barbabietola, cruda|24|84|3|17|201
452|Schwarzwurzel, roh|Black salsify, raw|Salsifis noir, cru|Scorzonera, cruda|24|21|3|14|219
453|Weisskohl, roh|White cabbage, raw|Chou blanc, cru|Cavolo bianco, crudo|24|46|6|14|152
454|Wirz, roh|Savoy cabbage, raw|Chou frisé (pommé), cru|Verza, cruda|24|30|1|20|114
455|Steinpilz, roh|Edible boletus, fresh|Bolet, cru|Fungo porcino, crudo|28|5|4|54|164
456|Radieschen, roh|Radish, red, raw|Radis rouge, cru|Ravanelli, crudi|24|15|1|9|57
457|Morchel, roh|Morel, fresh|Morille, crue|Spugnole, crude|28|5|3|25|119
458|Cicorino rot, roh|Radicchio red, raw|Chicorée rouge, crue|Cicoria rossa, cruda|24|16|1|14|79
459|Eisbergsalat, roh|Iceberg lettuce, raw|Salade Iceberg, crue|Lattuga iceberg, cruda|24|21|2|8|64
460|Thymian, roh|Thyme, fresh|Thym, cru|Timo, fresco|27|73|12|15|219
461|Salbei, roh|Sage, raw|Sauge, crue|Salvia, fresca|27|69|21|17|246
462|Rosmarin, roh|Rosemary, fresh|Romarin, cru|Rosmarino, fresco|27|77|25|8|260
463|Pfefferminze, roh|Peppermint, fresh|Menthe, crue|Menta, fresca|27|53|7|38|205
464|Basilikum, roh|Basil, raw|Basilic, cru|Basilico, fresco|27|51|8|31|194
465|Zuckerhutsalat, roh|Sugar loaf chicory, raw|Chicorée pain de sucre, crue|Cicoria bianca di Milano, cruda|24|15|2|12|67
466|Sojasprossen, roh|Soybean sprouts|Pousses de soja, crues|Germogli di soia, crudi|35|47|10|55|231
467|Endivie, roh|Endive, raw|Chicorée frisée/scarole, crue|Indivia riccia/scarola, cruda|24|12|2|18|68
468|Rucola, roh|Rocket, raw|Roquette, crue|Rucola, cruda|24|1|4|36|91
469|Aprikose, getrocknet|Apricot, dried|Abricot, sec|Albicocche, secche|29|591|5|29|1010
470|Zucker, weiss|Sugar, white|Sucre, blanc|Zucchero bianco|36|1000|0|0|1700
471|Zucker, braun|Sugar, brown|Sucre, roux, complet|Zucchero bruno|36|976|0|0|1660
472|Honig (Blütenhonig)|Honey, from flowers|Miel (miel de fleurs)|Miele (miele di fiori)|37|760|0|4|1300
473|Bohne, grün, getrocknet|Bean, green, dried|Haricot (vert) sec, cru|Fagiolini verdi, secchi|38|421|20|202|1340
474|Pflaume, roh|Plum, fresh|Prune, crue|Prugna, cruda|25|102|2|6|203
475|Pflaume, getrocknet|Prune, dried|Pruneau, sec|Prugna, secca|29|554|4|16|958
476|Quitte, roh|Quince, fresh|Coing, cru|Mela cotogna, cruda|25|73|5|4|197
477|Rosine, getrocknet|Raisins, dried (grape)/ sultanas|Raisin, sec|Uvetta, secca|29|732|9|30|1360
478|Traube, weiss, roh|Grape, green, fresh|Raisin, blanc, cru|Uva, bianca, cruda|25|152|3|7|292
479|Zwetschge, roh|Prune plum, fresh|Pruneau, cru|Prugne susine, crude|25|88|1|6|182
480|Kürbis, roh|Pumpkin, raw|Courge, crue|Zucca, cruda|24|46|1|11|119
481|Flunder, roh|Flounder, raw|Flet, cru|Passera pianuzza, cruda|15|0|16|165|339
482|Parmesan|Parmesan cheese|Parmesan|Parmigiano|39|0|310|305|1670
483|Gorgonzola|Gorgonzola|Gorgonzola|Gorgonzola|39|1|312|190|1480
484|Roquefort|Roquefort cheese|Roquefort|Formaggio Roquefort|40|0|339|192|1580
485|Mascarpone|Soft cheese, Mascarpone|Mascarpone|Mascarpone|13|41|445|45|1790
486|Hase (Durchschnitt), roh|Hare, fresh|Lièvre (moyenne), cru|Lepre (media), cruda|5|0|19|220|444
487|Hirsch (Durchschnitt), roh|Deer (average), raw|Cerf (moyenne), cru|Cervo (media), crudo|4|0|33|206|474
489|Wildschwein (Durchschnitt), roh|Wild boar, raw|Sanglier (moyenne), cru|Cinghiale (media), crudo|4|0|33|195|455
491|Gurke, in Essig eingelegt|Cucumber, pickled|Cornichon au vinaigre|Cetriolini, sott'aceto|41|21|1|7|59""",
    """492|Olive, grün, in Salzlake, abgetropft|Olive, green, in brine, drained|Olive, verte, en saumure, égouttée|Oliva, verde, in salamoia, sgocciolata|22|0|157|13|632
493|Olive, schwarz|Olive, black|Olive, noire|Olive, nere|22|8|172|14|722
494|Silberzwiebel, in Essig eingelegt|Pearl onion, pickled|Oignon au vinaigre|Cipolline, sott'aceto|41|49|2|9|116
495|Tête de Moine|Tête de Moine|Tête de Moine|Formaggio Tête de Moine|39|0|355|242|1720
497|Kartoffelstärke|Potato starch|Fécule de pommes de terre|Fecola di patate|19|831|1|6|1430
498|Colagetränk, gezuckert|Cola beverage, sweetened|Soda au cola, sucré|Bevanda gassata a base di cola zuccherata|42|100|0|0|170
499|Colagetränk, mit Süssstoffen|Cola beverage, with sweetener|Soda au cola, édulcoré|Bevanda gassata a base di cola edulcorata|43|0|0|0|1
501|Mineralwasser Contrex|Mineral water, Contrex|Eau minérale Contrex|Acqua minerale Contrex|7|0|0|0|0
505|Hüttenkäse, nature|Cottage cheese|Cottage cheese (fromage frais granulé), nature|Formaggio fresco granulato, al naturale|13|24|45|124|418
506|Ziger weiss|Ziger white|Sérac|Ricotta svizzera|13|33|72|109|508
507|Glarner Schabziger|Schabziger (Swiss green cheese)|Fromage aux herbes glaronnais|Formaggio alle erbe glaronese|39|0|5|316|557
508|Wein rot, 9 vol%|Wine red, 9 vol%|Vin rouge, 9 vol%|Vino rosso, 9 vol%|44|2|0|2|227
509|Wein rot, 12 vol%|Wine red, 12 vol%|Vin rouge, 12 vol%|Vino rosso, 12 vol%|44|3|0|2|290
510|Wein weiss, 11 vol%|Wine white, 11 vol%|Vin blanc, 11 vol%|Vino bianco, 11 vol%|44|20|0|1|294
511|Wein weiss, 12.5 vol%|Wine white, 12.5 vol%|Vin blanc, 12.5 vol%|Vino bianco 12.5 vol%|44|1|0|2|298
512|Apfelwein, 4 vol%|Cider, 4 vol%|Cidre de pomme, 4 vol%|Sidro di mele, 4 vol%|44|25|0|0|131
513|Apfelwein, 6.2 vol%|Cider, 6.2 vol%|Cidre de pomme, 6.2 vol%|Sidro di mele, 6.2 vol%|44|72|0|0|264
514|Wermut, 15 vol%|Vermouth, 15 vol%|Vermouth, 15 vol% (p.e. Martini)|Vermut, 15 vol%|44|129|0|1|554
515|Sherry, 18.5 vol%|Sherry, 18.5 vol%|Sherry, 18.5 vol%|Sherry, 18.5 vol%|44|36|0|1|492
516|Portwein, 18.5 vol%|Port, 18.5 vol%|Vin de Porto, 18.5 vol%|Vino di Porto, 18.5 vol%|44|117|0|2|617
517|Eierlikör, 16.5 vol%|Egg liqueur, 16.5 vol%|Liqueur aux oeufs, 16.5 vol%|Liquore all'uovo, 16.5 vol%|45|280|70|40|1190
518|Branntwein aus Getreide, 40 vol% (z.B. Whisky)|Spirits, grain, 40% vol (e.g. whisky)|Eau-de-vie de céréales, 40% vol (p.ex. Whisky)|Acquavite di cereali, 40% vol (p.es. Whisky)|46|1|0|0|1020
519|Branntwein aus Wein (z.B.Cognac, Brandy)|Spirits, wine (e.g. cognac, brandy)|Eau-de-vie de vin (p. ex. Cognac, brandy)|Acquavite di vino (p.es. Cognac, brandy)|46|20|0|0|994
520|Branntwein aus Zuckerrohr (z.B. Rum)|Spirits, sugar cane (e.g. rum)|Eau-de-vie de canne à sucre (p.ex. Rhum)|Acquavite di canna da zucchero (p.es. Rum)|46|0|0|0|969
521|Mineralwasser Evian (Cachat)|Mineral water, Evian (Cachat)|Eau minérale Evian (Cachat)|Acqua minerale Evian (Cachat)|7|0|0|0|0
522|Mineralwasser Henniez|Mineral water, Henniez|Eau minérale Henniez|Acqua minerale Henniez|7|0|0|0|0
523|Mineralwasser Passugger (Theophilquelle)|Mineral water, Passugger (Theophilquelle)|Eau minérale Passugger (Theophilquelle)|Acqua minerale Passugger (Theophilquelle)|7|0|0|0|0
524|Mineralwasser Perrier|Mineral water, Perrier|Eau minérale Perrier|Acqua minerale Perrier|7|0|0|0|0
525|Mineralwasser San Pellegrino|Mineral water, San Pellegrino|Eau minérale San Pellegrino|Acqua minerale San Pellegrino|7|0|0|0|0
526|Kondensmilch, gezuckert|Condensed milk, sweetened|Lait condensé, sucré|Latte condensato, zuccherato|11|543|100|80|1430
527|Kondensmilch, ungezuckert|Condensed milk, unsweetened|Lait condensé, non sucré|Latte condensato, non zuccherato|11|93|76|64|547
528|Ziegenmilch|Goat milk|Lait de chèvre|Latte di capra|11|42|32|28|238
529|Buttermilch|Buttermilk|Babeurre|Latticello|47|40|5|34|145
530|Greyerzer, vollfett|Greyerzer, at least 45% fidm|Gruyère, gras|Formaggio Gruyère, grasso|39|0|320|264|1630
531|Limburger (Münster)|Limburger (Münster) cheese|Limburger/Münster|Formaggio Limburger/Münster|39|0|214|200|1130
532|Raclettekäse|Raclette cheese|Fromage à raclette|Formaggio Raclette|39|0|279|259|1470
533|Reblochon|Reblochon cheese|Reblochon|Formaggio Reblochon|40|0|252|199|1270
534|Vacherin Mont d'Or|Vacherin Mont d'or|Vacherin Mont d'Or|Formaggio Vacherin Mont d'Or|40|0|232|172|1150
535|Mineralwasser Vittel|Mineral water, Vittel|Eau minérale Vittel|Acqua minerale Vittel|7|0|0|0|0
536|Freiburger Vacherin|Vacherin Fribourgeois|Vacherin fribourgeois|Vacherin friborghese|39|0|304|235|1520
537|Mineralwasser Rhäzünser|Mineral water, Rhäzünser|Eau minérale Rhäzünser|Acqua minerale Rhäzünser|7|0|0|0|0
538|Mineralwasser Adelbodner|Mineral water, Adelbodner|Eau minérale Adelbodner|Acqua minerale Adelbodner|7|0|0|0|0
539|Käse in Salzlake (Kuhmilch)|Feta, cow milk|Feta (lait de vache)|Formaggio in salamoia (di latte di mucca)|40|14|207|160|1060
540|Mineralwasser Allegra (Malix)|Mineral water, Allegra (Malix)|Eau minérale Allegra|Acqua minerale Allegra|7|0|0|0|0
541|Mineralwasser Arkina|Mineral water, Arkina|Eau minérale Arkina|Acqua minerale Arkina|7|0|0|0|0
548|Mineralwasser Zurzacher|Mineral water, Zurzacher|Eau minérale Zurzacher|Acqua minerale Zurzacher|7|0|0|0|0
549|Käse in Salzlake (Schaf- und Ziegenmilch)|Feta, ewe-/goat milk|Feta (lait de brebis et chèvre)|Formaggio in salamoia (di latte di pecora e capra)|40|7|243|148|1160
550|Mineralwasser Volvic|Mineral water, Volvic|Eau minérale Volvic|Acqua minerale Volvic|7|0|0|0|0
551|Schaumwein|Sparkling wine, champagne|Vin blanc mousseux (p.ex. Champagne)|Vino spumante (p.es.Champagne)|44|15|0|2|293
552|Sbrinz|Sbrinz|Sbrinz|Formaggio Sbrinz|39|0|332|280|1700
553|Appenzeller, vollfett|Appenzeller, at least 45% fidm|Appenzeller, gras|Formaggio Appenzeller, grasso|39|0|317|243|1590
554|Appenzeller, viertelfett|Appenzeller, at least 15% fidm|Appenzeller, quart-gras|Formaggio Appenzeller, un quarto grasso|39|0|114|331|985""",
    """555|Emmentaler, vollfett|Emmentaler cheese, at least 45% fidm|Emmentaler, gras|Formaggio Emmentaler grasso|39|0|326|284|1690
556|Tilsiter, pasteurisiert, vollfett|Tilsiter, pasteurized milk, at least 45% fidm|Tilsit au lait pasteurisé, gras|Formaggio Tilsiter di latte pastorizzato, grasso|39|0|280|241|1450
557|Tilsiter, Rohmilch, vollfett|Tilsiter, raw milk, at least 45% fidm|Tilsit au lait cru, gras|Formaggio Tilsiter di latte crudo, grasso|39|0|302|256|1550
558|Schmelzkäse, Scheibe, viertelfett|Processed cheese, 15% fidm, slice|Fromage fondu en tranches, quart-gras|Formaggio fuso a fette, un quarto grasso|48|0|86|194|648
559|Schmelzkäse, Scheibe, vollfett|Processed cheese, 45% fidm, slice|Fromage fondu en tranches, gras|Formaggio fuso a fette, di latte intero|48|0|250|228|1310
560|Schmelzkäse, streichfähig, viertelfett|Processed cheese, 15% fidm, spreadable|Fromage fondu à tartiner, quart-gras|Formaggio fuso da spalmare, un quarto grasso|48|0|93|164|624
561|Schmelzkäse, streichfähig, vollfett|Processed cheese, 45% fidm, spreadable|Fromage fondu à tartiner, gras|Formaggio fuso da spalmare, di latte intero|48|0|212|141|1020
562|Birnensaft|Pear juice|Jus de poire|Succo di pere|49|116|2|4|214
563|Schmelzkäse, Scheibe, Rahm|Processed cheese, 50% fidm, slice|Fromage fondu en tranches, à la crème|Formaggio fuso a fette, alla panna|48|0|300|143|1350
564|Tomatensaft|Tomato juice|Jus de tomate|Succo di pomodoro|50|29|1|8|68
565|Schmelzkäse, streichfähig, Rahm|Processed cheese, 50% fidm, spreadable|Fromage fondu à tartiner, à la crème|Formaggio fuso da spalmare, alla panna|48|0|294|129|1310
566|Karottensaft|Carrot juice|Jus de carotte|Succo di carota|50|66|1|7|134
567|Frischkäse, Doppelrahm|Cream cheese, min. 60% fidm|Fromage frais, double crème|Formaggio fresco, alla doppia panna|13|45|321|111|1450
568|Apfelsaft|Apple juice|Jus de pomme|Succo di mele|49|114|1|2|204
569|Sirup unverdünnt|Syrup undiluted|Sirop concentré|Sciroppo non diluito|51|706|1|1|1210
570|St. Paulin|St. Paulin cheese|St. Paulin|Formaggio St. Paulin|39|0|264|218|1350
571|Quark, nature, halbfett|Curds, plain, half fat|Séré, nature, mi-gras|Quark, natuale, semigrasso|13|41|50|94|415
572|Orangennektar|Orange nectar|Nectar d'orange|Nettare d'arancia|52|101|0|3|178
573|Traubensaft|Grape juice|Jus de raisin|Succo d'uva|49|163|1|3|285
574|Sauerrahm|Sour cream (crème fraîche) 35% fat|Crème acidulée|Panna acidula|12|28|350|24|1380
575|Saurer Halbrahm|Sour cream 15% fat|Demie-crème acidulé|Panna acida, semigrassa|12|32|166|27|715
576|Orangensaft|Orange juice|Jus d'orange|Succo d'arancia|49|96|1|6|180
578|Magermilchpulver|Skimmed milk powder|Lait écrémé en poudre|Latte scremato, in polvere|11|505|10|343|1480
581|Kakaopulver, ohne Zucker|Cocoa powder, without sugar|Cacao en poudre, non sucré|Cacao in polvere, senza zucchero|16|116|206|224|1580
583|Kakaobutter|Kakaobutter|Beurre de cacao|Burro di cacao|9|0|1000|0|3700
585|Vollmilchpulver|Whole milk powder|Lait entier en poudre|Latte intero, in polvere|11|351|262|247|2010
587|Joghurt, nature, mager|Yogurt, low fat|Yogourt, nature, maigre|Yogurt, naturale magro|10|55|1|47|178
588|Joghurt mit Früchten, mager, mit Süssstoffen|Yogurt with fruit, low fat, with sweetener|Yogourt maigre aux fruits, édulcoré|Yogurt alla frutta, magro con edulcoranti|10|70|1|45|206
589|Distelöl|Safflower oil|Huile de carthame|Olio di cartamo|30|0|1000|0|3700
590|Joghurt mit Aroma, mager, mit Süssstoffen|Yogurt flavored, low fat, with sweetener|Yogourt maigre avec arômes, édulcoré|Yogurt con aromi, magro con edulcoranti|10|70|1|44|198
591|Olivenöl|Olive oil|Huile d'olive|Olio d'oliva|30|0|1000|0|3700
592|Traubenkernöl|Grape seed oil|Huile de pépins de raisin|Olio di vinaccioli|30|0|1000|0|3700
593|Weizenkeimöl|Wheat germ oil|Huile de germes de blé|Olio di germi di grano|30|0|1000|0|3700
594|Schweineschmalz|Pork lard|Saindoux|Strutto|9|0|1000|0|3700
595|Limonade, mit Aroma, gezuckert|Soft drink, with flavor, sweetened|Limonade, avec arômes, sucrée|Limonata con aromi, zuccherata|42|91|0|0|155
596|Erdnussöl|Peanut oil|Huile d'arachide|Olio di arachidi|30|0|1000|0|3700
598|Sonnenblumenöl|Sunflower oil|Huile de tournesol|Olio di semi di girasole|30|0|1000|0|3700
600|Rapsöl|Rapeseed oil|Huile de colza|Olio di colza|30|0|1000|0|3700
601|Kokosfett|Coconut fat|Graisse de coco|Grasso di cocco|9|0|990|8|3680
602|Molke, süss|Sweet whey|Petit lait, doux|Siero di latte, dolce|47|47|2|8|102
603|Sojaöl|Soybean oil|Huile de soja|Olio di soia|30|0|1000|0|3700
605|Zitronensaft|Lemon juice|Jus de citron|Succo di limone|49|25|2|4|122
612|Milchschokolade mit Nüssen|Milk chocolate with nuts|Chocolat au lait, avec noisettes|Cioccolato al latte con nocciole|16|462|381|87|2370
613|Brie, vollfett|Brie, at least 45% fidm|Brie, gras|Formaggio Brie, grasso|40|0|235|214|1230
614|Camembert, vollfett|Camembert, at least 45% fidm|Camembert, gras|Formaggio Camembert, grasso|40|0|237|208|1230
615|Tomme|Tomme cheese|Tomme|Tomino|40|0|225|203|1180
616|Brie, Rahm|Brie, at least 50% fidm|Brie, à la crème|Formaggio Brie, alla panna|40|0|300|177|1420
617|Ananas in Sirup, Konserve, abgetropft|Pineapple in syrup, canned, drained|Ananas, au sirop, en conserve, égoutté|Ananas, sciroppato, in scatola, sgocciolata|53|159|1|5|295
619|Camembert, Rahm|Camembert, at least 50% fidm|Camembert, à la crème|Formaggio Camembert, alla panna|40|0|317|171|1460
620|Birne in Sirup, Konserve, abgetropft|Pear in syrup, canned, drained|Poire, au sirop, en conserve, égouttée|Pera, sciroppata, in scatola, sgocciolata|53|152|4|4|298
621|Aprikose in Sirup, Konserve, abgetropft|Apricot in syrup, canned, drained|Abricot, au sirop, en conserve, égoutté|Albicocca, sciroppata, in scatola, sgocciolata|53|137|1|9|264
622|Camembert, halbfett|Camembert, at least 25% fidm|Camembert, mi-gras|Formaggio Camembert, semigrasso|40|0|100|244|785""",
    """624|Pfirsich in Sirup, Konserve, abgetropft|Peach in syrup, canned, drained|Pêche, au sirop, en conserve, égouttée|Pesca, sciroppata, in scatola, sgocciolata|53|186|1|7|346
625|Pfirsich mit Süssungsmittel, Konserve, abgetropft|Peach with sweetener, canned, drained|Pêche, avec édulcorant, en conserve, égouttée|Pesca, con edulcorante, in scatola, sgocciolata|53|81|1|8|170
627|Apfelmus, gezuckert (Konserve)|Applesauce, sweetened, canned|Compote de pommes, sucrée, conserve|Mele, purea, zuccherata, conserva|53|205|3|3|379
628|Apfelmus, ungezuckert (Konserve)|Applesauce, unsweetened, canned|Compote de pommes, non sucrée, conserve|Mele, purea, non zuccherata, conserva|53|117|3|3|232
629|Champignon (Konserve)|Mushroom, canned|Champignons de Paris, conserve|Funghi prataioli, conserva|28|5|3|22|77
630|Erbse (Konserve)|Green peas, canned|Petit-pois, conserve|Piselli, conserva|41|128|8|48|366
631|Weichkäse, Doppelrahm|Soft cheese, 60% fidm|Fromage à pâte molle, double crème|Formaggio morbido, alla doppia panna|40|0|375|97|1550
632|Zuckermais (Konserve)|Sweet corn canned|Maïs doux (grains), conserve|Mais dolce, conserva|41|182|17|30|441
633|Maiskölbchen, in Essig eingelegt|Sweet corn cob, pickled|Maïs doux (petits épis) au vinaigre|Pannocchiette di mais, sott'aceto|41|210|14|34|500
634|Kochsalz ohne Jod und Fluor|Table salt without iodine and fluoride|Sel de cuisine sans iode ni fluor|Sale da cucina senza iodio e fluoro|54|0|0|0|0
635|Ketchup|Ketchup|Ketchup|Ketchup|55|260|4|20|498
636|Tomatenpüree|Tomato paste|Concentré de tomates|Concentrato di pomodoro|41|129|2|45|326
637|Tomate, geschält (Konserve)|Tomato, peeled (pelati), canned|Tomate, pelée, conserve|Pomodoro, pelato, conserva|41|38|1|11|93
638|Rind, Schulter, Braten, roh|Beef, shoulder (roast), raw|Boeuf, épaule, rôti, cru|Manzo, spalla, arrosto, crudo|2|0|35|216|495
639|Rind, Filet, roh|Beef, filet, raw|Boeuf, filet, cru|Manzo, filetto, crudo|2|0|40|219|520
640|Rind, Eckstück, roh|Beef, round, schnitzel, raw|Boeuf, coin, tranche, cru|Manzo, fettina, cruda|2|0|23|226|469
641|Milchschokolade mit Weinbeeren, Nüssen und Mandeln|Milk chocolate with raisins, nuts, almonds|Chocolat au lait avec raisins secs, noisettes et amandes|Cioccolato al latte con uva secca, nocciole e mandorle|16|527|285|84|2130
642|Branchli (Milchschokolade mit Haselnusscrèmefüllung)|Milk chocolate filled with nuts (chocolate bar)|Chocolat au lait, fourré à la crème de noisettes|Cioccolato al latte ripieno di crema alle nocciole|16|491|354|83|2320
643|Milchschokolade mit Mandel-Honig-Nougat|Milk chocolate with almond, honey, nougat|Chocolat au lait, avec nougat aux amandes et au miel|Cioccolato al latte con nougat/torrone alle mandorle e miele|16|548|313|73|2230
644|Kirsch|Spirits, Kirsch, Cherry Schnaps|Eau-de-vie de cerises (Kirsch)|Acquavite di ciliegie (Kirsch)|46|0|0|0|1020
646|Spirituosen 40 vol% (z.B. Vodka, Gin)|Spirits, 40 vol% (e.g. Vodka, gin)|Eaux-de-vie, 40 % vol (p.ex. Vodka, Gin)|Acquavite 40 % vol (Vodka, Gin)|46|0|0|0|969
647|Sauerkraut, in Essig eingelegt|Sauerkraut, pickled|Choucroute, marinée au vinaigre|Crauti, sott’aceto|41|17|3|13|80
648|Rind, Hals, roh|Beef, ragout (goulash), raw|Boeuf, cou, ragoût (goulache), cru|Manzo, collo, spezzatino (gulash), crudo|2|0|81|193|626
650|Bratensauce, gebunden|Gravy, thickened|Sauce de rôti, liée|Salsa d'arrosto, legata|55|46|30|16|221
651|Bratensauce, klar|Gravy, brown|Sauce de rôti, claire|Salsa d'arrosto, chiara|55|35|25|15|182
652|Jägersauce|Huntsman sauce|Sauce chasseur|Salsa alla cacciatora|55|80|18|22|245
653|Bolognaisesauce|Ground meat sauce|Sauce bolognaise|Ragù alla bolognese|55|83|40|63|402
654|Milchschokolade mit Alkoholfüllung|Milk chocolate, filled with alcohol|Chocolat au lait fourré à l‘alcool|Cioccolato al latte ripieno di alcool|16|591|228|56|2030
655|Milchschokolade mit Crèmefüllung (Gianduja, Nougat)|Milk chocolate, filled with cream (gianduja, nougat)|Chocolat au lait fourré à la crème (Gianduja, Nougat)|Cioccolato al latte ripieno di crema (Gianduja, Nougat/Torrone)|16|476|381|79|2380
656|Rind, Zunge, roh|Beef, tongue, raw|Boeuf, langue, crue|Manzo, lingua, cruda|2|37|130|160|816
657|Rind, Leber, roh|Beef, liver, raw|Boeuf, foie, cru|Manzo, fegato, crudo|2|53|43|205|597
658|Kalb, Schulter, Braten, roh|Veal, shoulder, roast, raw|Veau, épaule, rôti, cru|Vitello, spalla, arrosto, crudo|0|0|46|202|514
660|Kalb, Filet, roh|Veal, filet, raw|Veau, filet, cru|Vitello, filetto, crudo|0|0|38|212|502
661|Kalb, Haxe, roh|Veal, knuckle, raw|Veau, jarret, cru|Vitello, geretto, crudo|0|0|37|207|487
662|Kalb, Eckstück, roh|Veal, round, schnitzel, raw|Veau, noix, escalope, crue|Vitello, scaloppina, cruda|0|0|16|222|434
663|Paprika (Gewürz)|Paprika (spice)|Paprika (épice)|Paprica|54|349|130|148|1490
664|Bouillon, Gemüse, zubereitet|Bouillon, vegetable, prepared|Bouillon de légumes, preparé|Brodo di verdura, preparato|56|4|4|3|26
665|Bouillon, Geflügel, zubereitet|Bouillon, poultry, prepared|Bouillon de poule, preparé|Brodo di pollo preparato|56|3|3|3|21
666|Hollandaisesauce|Hollandaise sauce|Sauce hollandaise|Salsa olandese|55|93|180|30|876
667|Tomatensauce|Tomato sauce|Sauce tomate|Salsa al pomodoro|55|97|21|18|288
668|Bouillon, Fleisch, zubereitet|Bouillon, meat, prepared|Bouillon de viande, preparé|Brodo di carne preparato|56|2|3|3|20
669|Bündner Gerstensuppe|Graubünden barley soup|Soupe d'orge des Grisons|Zuppa d'orzo grigionese|56|67|9|14|175
670|Tomatensuppe|Tomato soup|Soupe de tomate|Zuppa al pomodoro|56|63|10|7|163
671|Minestrone|Minestrone|Minestrone|Minestrone|56|70|18|20|221
672|Kalb, Milken, roh|Veal, sweetbread, raw|Veau, ris, cru|Vitello, animella, cruda|0|0|30|172|404
673|Kalb, Niere, roh|Veal, kidney, raw|Veau, rognon, cru|Rognone di vitello, crudo|0|10|31|158|400
674|Kalb, Zunge, roh|Veal, tongue, raw|Veau, langue, crue|Vitello, lingua, cruda|0|19|122|172|776
675|Lamm, Filet, roh|Lamb (sheep), filet, raw|Agneau, filet, cru|Agnello, filetto, crudo|1|0|45|204|513""",
    """676|Schwein, Schulter, Braten, roh|Pork, chuck, roast, raw|Porc, épaule, rôti, cru|Maiale, spalla, arrosto, crudo|3|0|92|246|757
677|Schwein, Filet, roh|Pork, filet, raw1|Porc, filet mignon, cru|Maiale, filetto, crudo|3|0|36|222|509
678|Schwein, Haxe, roh|Pork, knuckle, raw|Porc, jarret, cru|Maiale, geretto, crudo|3|7|76|256|726
679|Schwein, Eckstück, roh|Pork, round, schnitzel, raw|Porc, noix, tranche, crue|Maiale, fesa francese, cruda|3|0|27|226|484
681|Erdnuss-Flips|Peanut curls|Flips aux cacahuètes|Snack Flips di arachidi|33|565|242|132|2120
683|Pilzsauce, gebunden|Mushroom sauce, thickened|Sauce aux champignons, liée|Salsa ai funghi, legata|55|86|89|41|549
684|Gulaschsuppe|Goulash soup|Soupe goulache|Zuppa gulasch|56|63|24|48|281
685|Pferd, Filet, roh|Horse, filet, raw|Cheval, filet, cru|Cavallo, filetto, crudo|5|0|29|214|471
686|Kaninchen (Durchschnitt), roh|Hare, meat, raw|Lapin (moyenne), cru|Coniglio (media), crudo|5|0|75|205|626
687|Ziege (Durchschnitt), roh|Goat (average), raw|Chèvre (moyenne), crue|Capra (media), cruda|5|0|79|195|623
688|Pilzsuppe|Mushroom soup|Soupe velouté de champignons|Zuppa di funghi|56|55|12|11|160
689|Schwein, Leber, roh|Pork, liver, raw|Porc, foie, cru|Maiale, fegato, crudo|3|9|49|207|549
691|Hinterschinken|Ham, cooked|Jambon cuit de derrière|Prosciutto cotto di coscia|57|7|23|202|440
692|Vorderschinken|Pork, ham from shoulder, cooked|Jambon cuit de devant|Prosciutto cotto di spalla|57|4|33|186|445
693|Rohschinken|Ham, raw|Jambon cru|Prosciutto, crudo|58|3|115|310|958
694|Rahmglace, Frucht|Ice cream, dairy, fruit|Crème glacée, aux fruits|Gelato alla panna, gusto frutta|59|247|80|35|775
696|Konfitüre|Jam|Confiture|Marmellata|37|587|5|5|1040
697|Konfitüre, energievermindert mit Süssstoffen|Jam, low calorie with sweetener|Confiture, avec valeur énergétique réduite, édulcorée|Marmellata, a valore energetico ridotto con edulcoranti|37|319|5|5|576
701|Rippli (Nierstück), roh|Pork, loin, cured, raw|Carré (filet) de porc fumé, cru|Lonza affumicata, cruda|57|5|75|217|655
703|Haselnuss-Schokolade-Brotaufstrich|Hazelnut-chocolate spread|Pâte à tartiner aux noisettes et au chocolat|Crema da spalmare alle nocciole e cioccolato|37|559|328|60|2290
704|Kochspeck|Bacon for cooking|Lard à cuire, fumé|Pancetta affumicata da cuocere|58|6|276|178|1330
705|Bresaola|Bresaola (cured beef)|Bresaola|Bresaola|58|4|26|324|655
707|Rohessspeck|Bacon, raw|Lard à manger cru|Pancetta (speck)|58|6|343|221|1660
708|Palmöl - Palmfett|Palm oil, palm fat|Graisse de palme - Huile de palme|Grasso di palma - Olio di palma|60|0|999|0|3700
709|Trockenfleisch|Dried meat (Hobel-, Bündner-, Walliser-, Tessiner- dried meat)|Viande séchée (des Grisons, du Tessin, du Valais)|Carne secca (dei Grigioni, del Ticino o del Vallese)|58|4|35|393|804
711|Poulet, ganz, mit Haut, roh|Chicken, whole, with skin, raw|Poulet entier, avec peau, cru|Pollo, intero con pelle, crudo|6|0|103|188|701
713|Truthahn, Brust, Schnitzel oder Geschnetzeltes, roh|Turkey, breast (schnitzel, ground), raw|Dinde, poitrine, escalope ou émincé, cru|Tacchino, petto, scaloppina o sminuzzato, crudo|6|0|15|240|463
715|Coppa|Coppa (cured pork meat)|Coppa|Coppa|58|3|225|288|1330
717|Mostbröckli|Mostbröckli (smoked and dried beef), raw|Mostbröckli|Carne secca appenzellese, cruda|58|5|19|326|633
718|Rollschinken|Rollschinken, cured and smoked pork meat|Jambon roulé|Prosciutto arrotolato|57|12|106|203|758
719|Rind, Brust, roh|Beef, breast, raw|Boeuf, poitrine, crue|Manzo, petto, crudo|2|0|125|189|784
732|Melasse, Melassesirup|Molasses|Mélasse, sirop de mélasse|Melassa, sciroppo di melassa|37|672|0|12|1160
734|Weizen (Weichweizen), ganzes Korn|Wheat, soft, whole grain|Blé tendre, grains entiers|Frumento (grano tenero), chicco intero|32|596|18|114|1380
739|Gerstenflocken|Barley flakes|Orge, flocons|Fiocchi di orzo|17|661|15|85|1410
740|Banane, gedörrt|Banana, dried (banana chips)|Banane, déshydratée (chips)|Chips di banana secca|29|807|18|39|1570
741|Banane, getrocknet|Banana, dried|Banane, mi-sèche|Banana, secca|29|602|10|30|1160
742|Kokosnuss, getrocknet (Kokosrapseln, Kokosflocken)|Coconut, dried (coco flakes)|Noix de coco, sèche|Noce di cocco, secca|22|53|613|76|2690
748|Roggenmehl, halbweiss, Typ 815|Rye flour Type 815|Farine de seigle, type 815|Farina di segale tipo 815|19|710|10|69|1420
749|Roggenmehl, Vollkorn, Schrot, Typ 1800|Rye flour (wholemeal) Type 1800|Farine de seigle, complète, type 1800|Farina di segale, integrale, cruschello tipo 1800|19|566|15|108|1350
750|Paniermehl|Breadcrumbs|Chapelure|Pangrattato|19|735|21|127|1580
751|Erdnussbutter|Peanut butter|Beurre d'arachides|Burro di arachidi|61|125|518|261|2630
752|Roggenmehl, Ruch, Typ 1050|Rye flour Type 1050|Farine de seigle, type 1050|Farina di segale tipo 1050|19|678|12|90|1440
753|Heilbutt, Atlantisch, roh|Halibut, Atlantic, raw|Flétan de l'Atlantique, cru|Halibut, crudo|15|0|39|206|495
754|Seelachs, roh|Fish, pollock (saithe), raw|Lieu noir, cru|Merluzzo nero, crudo|15|0|8|193|358
755|Seezunge, roh|Fish, sole, raw|Sole, crue|Sogliola, cruda|15|0|6|187|340
756|Thunfisch, roh|Fish, tuna, raw|Thon, cru|Tonno, crudo|15|0|13|258|485
757|Sardine, roh|Fish, sardine, raw|Sardine, crue|Sardina, cruda|15|0|61|198|562
758|Cotechino|Cotechino (pork sausage)|Cotechino|Cotechino|58|0|423|172|1860
759|Zampone|Zampone|Zampone|Zampone|3|0|316|191|1490
760|Seehecht, roh|Fish, hake, raw|Merlu, cru|Nasello, crudo|15|0|6|170|313
761|Miesmuschel, roh|Molluscs, blue mussel, raw|Moule, crue|Cozze, crude|62|34|27|117|357
762|Kochsalz mit Jod|Table salt iodized|Sel de cuisine avec iode|Sale da cucina con iodio|54|0|0|0|0
763|Bäckerhefe, gepresst|Yeast (baking), pressed|Levure de boulangerie, pressée|Lievito per pane, pressato|63|11|12|167|402
764|Kalmar, roh|Squid, raw|Calamar, cru|Calamaro, crudo|62|22|12|144|326
765|Egli, roh|Eurasian perch, raw|Perche, crue|Pesce Persico, crudo|20|0|7|180|334""",
    """766|Garnele, geschält, roh (frisch oder tiefgekuhlt)|Shrimp, peeled, raw (fresh or frozen)|Crevette, décortiquée, crue (fraîche ou surgelée)|Gambero, sgusciato, crudo (fresco o surgelato)|62|0|8|166|313
767|Scampi (Kaisergranat), roh|Norway lobster, raw|Langoustine, crue|Scampo, crudo|62|8|13|196|395
768|Traubenzucker|Glucose|Sucre de raisin|Zucchero d'uva|36|998|0|0|1700
769|Haferkleie|Oat bran, raw|Son d'avoine|Crusca d'avena|17|508|70|185|1560
770|Surimi|Surimi|Surimi|Surimi|64|118|49|83|527
771|Mayonnaise|Mayonnaise|Mayonnaise|Maionese|65|26|752|14|2850
772|Mayonnaise, kalorienvermindert|Mayonnaise, low calorie|Mayonnaise, à valeur énergétique réduite|Maionese, a valore energetico ridotto|65|33|345|9|1350
773|Fischstäbchen, paniert und vorfritiert|Fish fingers (sticks), breaded and pre deep fried|Bâtonnet de poisson, pané et préfrit|Bastoncino di pesce, impanato e prefritto|15|155|119|155|972
774|Terrine de Campagne|Terrine de campagne|Terrine de campagne|Paté di campgagna|57|9|265|136|1230
775|Fruchtcocktail in Sirup, Konserve, abgetropft|Fruit cocktail in syrup, canned, drained|Macédoine de fruits, au sirop, en conserve, égouttée|Macedonia di frutta, sciroppata, in scatola, sgocciolata|53|173|2|6|326
776|Leberwurst|Liver sausage|Boudin blanc|Salsiccia di fegato|57|5|191|198|1050
777|Fruchtcocktail mit Süssungsmittel, Konserve, abgetropft|Fruit cocktail with sweetener, canned, drained|Macédoine de fruits, avec édulcorant, en conserve, égouttée|Macedonia di frutta, con edulcorante, in scatola, sgocciolata|53|95|2|7|197
778|Blutwurst|Black pudding|Boudin|Sanguinaccio|57|25|109|102|619
779|Pantli|Pantli, beef and pork sausage|Pantli|Pantli|58|9|500|211|2220
780|Saucisson|Saucisson sausage|Saucisson|Salsiccia "Saucisson"|58|5|364|182|1670
781|Saucisse aux choux|Cabbage sausage|Saucisse aux choux|Saucisse aux choux|58|16|324|159|1500
783|Salametti|Salametti|Salametto|Salametto|58|3|314|148|1420
786|Luganighe|Luganighe|Luganiga|Luganiga|58|5|224|217|1210
787|Bauernschüblig|Peasant's Schüblig|Schüblig de campagne|Schüblig di campagna|58|3|485|213|2170
789|Bierwurst|Bierwurst (coarse heat-treated, cured & smoked sausage, beef and pork)|Saucisse du brasseur|Salsiccia del birraio|66|0|254|156|1210
790|Berner Zungenwurst|Bernese tongue sausage|Saucisse bernoise (à la langue)|Salsiccia bernese (di lingua)|66|0|294|173|1380
791|Schützenwurst|Schützenwurst sausage|Boule de Bâle|Salsiccia del cacciatore|66|2|230|92|1010
792|St. Galler Schüblig|St. Gall Schüblig sausage|Schüblig de Saint-Gall|Schüblig di San Gallo|66|2|207|126|983
796|Wildfleischterrine|Terrine, game meat|Terrine de gibier|Terrina di cacciagione|4|16|187|165|1010
797|Fondue klassisch, zubereitet|Fondue, prepared|Fondue classique, préparée|Fondue classico, preparato|67|10|220|183|1270
798|Doppelrahm, pasteurisiert|Cream, at least 45 % milk fat, pasteurized|Double crème, pasteurisée|Doppia panna, pastorizzata|12|27|500|19|1930
799|Teigwaren mit Ei, trocken|Pasta with egg, dry|Pâtes alimentaires aux oeufs, sèches|Pasta all'uovo, secca|68|699|28|133|1550
800|Teigwaren ohne Ei, trocken|Pasta egg-free, dry|Pâtes alimentaires sans oeufs, sèches|Pasta, secca|68|705|12|126|1500
801|Teigwaren ohne Ei, Vollkorn, trocken|Wholemeal pasta egg-free, dry|Pâtes alimentaires au blé complet, sèches|Pasta integrale, secca|68|606|25|126|1430
802|Vollkornreiswaffel|Wholemeal rice waffles|Gallette de riz complet|Galletta di riso integrale|69|815|28|77|1650
803|Tee, ungezuckert|Tea, no sugar added|Thé, non sucré|Té, non zuccherato|70|0|0|0|0
804|Eistee, gezuckert|Ice Tea, sweetened|Thé froid, sucré|Té freddo, zuccherato|71|75|0|0|128
805|Rollmops|Rollmops (pickled herring)|Rollmops|Rollmops|64|30|138|137|795
806|Pudding, Caramel|Pudding, caramel|Flan au caramel|Budino, al caramello|72|230|21|34|527
807|Schokoladencrème|Chocolate sauce|Crème au chocolat|Crema, al cioccolato|72|200|30|36|515
809|Pudding, Vanille|Pudding, vanilla|Flan à la vanille|Budino, alla vaniglia|72|180|21|28|429
810|Pudding, Schokolade|Pudding, chocolate|Flan au chocolat|Budino, al cioccolato|72|210|26|30|511
813|Kartoffel, geschält, roh|Potato, peeled, raw|Pomme de terre, épluchée, crue|Patate, pelate, crude|73|156|1|20|320
815|Erbsen und Karotten (Konserve)|Green peas and carrots, canned|Petit-pois et carottes, conserve|Piselli e carote, conserva|41|96|6|42|288
816|Bier, Lager|Beer, lager|Bière blonde|Birra, lager|74|31|0|5|176
817|Fünfkornbier|Beer, five grain|Bière aux cinq céréales|Birra ai cinque cereali|74|20|0|6|164
818|Ofen-Frites, tiefgekühlt|French fries for oven, deep-frozen|Frites au four, surgelées|Patate fritte al forno, surgelate|73|234|51|24|645
819|Mortadella|Mortadella|Mortadella|Mortadella|66|8|266|157|1270
820|Butterzopf|Braided white bread made with butter|Tresse au beurre|Treccia al burro|75|457|114|90|1370
821|Weizenvollkornbrot|Wholewheat bread|Pain complet de froment|Pane integrale di grano|75|383|13|86|899
822|Butterweggli|Weggli, bread roll made with butter|Petit pain au lait|Panino al latte|75|473|87|94|1300
823|Weissbrot|White bread|Pain blanc|Pane bianco|75|489|8|85|1030
824|Walliser Roggenbrot|Rye bread from Valais|Pain de seigle valaisan|Pane di segale vallesano|75|388|10|76|920
825|Toastbrot, Vollkorn|Bread for toasting, wholemeal|Pain de mie, complet|Pane per toast integrale|75|437|49|93|1140
826|Toastbrot mit Pflanzenölen|Bread for toasting, white, made with vegetable oil|Pain de mie à l'huile végétale|Pane per toast all'olio vegetale|75|492|33|87|1130
827|Toastbrot mit Butter|Bread for toasting, white, made with butter|Pain de mie au beurre|Pane per toast al burro|75|457|104|89|1330
828|Tessinerbrot|White bread from Ticino|Pain tessinois|Pane ticinese|75|571|52|103|1360
829|Ruchbrot|Brown bread|Pain bis|Pane bigio|75|443|12|95|992
830|Roggenbrot mit Sauerteig|Rye bread with sour dough|Pain de seigle au levain|Pane di segale (con lievito)|75|390|9|65|887
831|Baumnussbrot|Bread with walnuts|Pain aux noix|Pane alle noci|75|302|179|92|1380""",
    """832|Laugenbrötli (mit jodiertem Kochsalz)|Lye roll (with iodized salt)|Petit pain de Sils (avec sel iodé)|Panino di Sils (con sale iodato)|75|489|53|93|1200
833|Halbweissbrot|Semi-white bread|Pain mi-blanc|Pane semi-bianco|75|464|11|94|1020
834|Buttergipfeli, Vollkorn|Butter croissant, wholemeal|Croissant au beurre, complet|Cornetto al burro, integrale|75|373|197|68|1520
835|Laugengipfeli (mit jodiertem Kochsalz)|Croissant, pretzel (with iodized salt)|Croissant de Sils (avec sel iodé)|Cornetto di Sils (con sale iodato)|75|394|250|91|1770
836|Buttergipfeli, hell|Butter croissant, white|Croissant au beurre, à la farine blanche|Cornetto al burro, bianco|75|435|242|87|1800
839|Bierhefe, getrocknet|Yeast, dried|Levure de bière, séchée|Lievito di birra, secco|76|265|42|479|1500
842|Bürli (halbweiss)|Bread roll (semi white)|Petit pain "Bürli" (farine mi-blanche)|Panino "Bürli" (farina semibianca)|75|414|10|86|912
843|St. Galler Bürli (halbweiss)|Bread roll from St. Gallen (semi white)|Bürli de St. Gall (farine mi-blanche)|Bürli di San Gallo (farina semi-bianca)|75|446|10|91|979
844|Mütschli|Bread roll, white|Petit pain|Panino|75|518|8|87|1080
845|Pariserbrot|Baguette|Baguette parisienne|Pane parigino|75|512|9|90|1080
846|Roggenschrotbrot|Rye bread with rye grist|Pain au gruau de seigle|Pane di tritello di segale|75|400|11|77|950
851|Berliner|Berliner pastry|Boule de Berlin|Bombolone farcito|18|440|137|62|1380
852|Löffelbiscuit|Ladyfinger cookie|Pélerines|Biscotti savoiardi|77|718|83|122|1740
855|Orangeat|Candied orange peel|Orangeat, écorce d'orange confite|Buccia d'arancia candita|78|743|3|4|1300
856|Zitronat|Candied lemon peel|Écorce de citron confite, citronat|Cedro candito|78|700|4|4|1230
858|Rösti (Fertig-Rösti), ungebraten|Rosti (shredded potatoes), unprepared|Rösti (produit tout prêt, à rôtir)|Rösti (patate pronte da arrostire, prodotto pronto al consumo)|73|149|41|19|453
859|Biber (Mandel- und/oder Haselnussfüllung)|Biber (Ginger bread type, filled with almond and/or hazelnut)|Biber (fourré aux amandes et/ou noisettes)|Biber (con ripieno di mandorle e/o nocciole)|18|651|102|85|1650
860|Kartoffelflocken mit Milchpulver und Salz (Instant-Kartoffelstock)|Potato flakes with milk powder and salt (instant mashed potatoes)|Flocons de pomme de terre, avec poudre de lait et sel (purée instantanée)|Fiocchi di patate, in polvere con latte e sale (purea istantanea)|73|655|53|113|1540
862|Birnwegge|Birnwegge, pastry with pear|Chausson aux poires|Pasticcino alle pere|18|572|104|49|1520
863|Kartoffelstock, zubereitet (mit Vollmilch und Butter)|Mashed potatoes, prepared (with full fat milk and butter)|Purée de pommes de terre, préparée (avec du lait entier et du beurre)|Purea di patate, preparata (con latte intero e burro)|73|129|35|22|398
864|Brunsli, hausgemacht|Brunsli (chocolate cookie), homemade|Brun de Bâle, fait maison|Brunsli di Basilea, fatti in casa|77|433|298|149|2150
866|Instant-Kartoffelstock, zubereitet (mit Wasser und Butter)|Mashed potatoes, instant, prepared (with water and butter)|Purée de pommes de terre, préparée (avec de l'eau et du beurre)|Purea di patate, preparata (con acqua e burro)|73|115|28|20|337
867|Chräbeli (Anisgebäck), hausgemacht|Chräbeli (aniseed cookie), homemade|Biscuit à l'anis, fait maison|Chräbeli (biscotti all'anice), fatti in casa|77|753|29|86|1550
868|Amaretti (hart)|Amaretti (hard)|Amaretti (durs)|Amaretti (duri)|77|767|130|88|1950
869|Haselnussmakrone, hausgemacht|Hazelnut macaroon, homemade|Macaron aux noisettes, fait maison|Amaretto alle nocciole, fatto in casa|77|375|370|122|2260
871|Haselnussstängeli, hausgemacht|Nut sticks, homemade|Bâtonnet aux noisettes, fait maison|Bastoncini alle nocciole, fatti in casa|77|470|366|105|2360
874|Prussien|Prussian cookie|Coeurs de France|Biscotti prussiani|77|538|224|47|1830
875|Sablé, Butter, hausgemacht|Short bread cookie (Sablé), homemade|Sablé, au beurre, fait maison|Frollini, fatti in casa|77|531|262|59|1980
876|Zimtstern, hausgemacht|Cinnamon cookie, star-shaped, homemade|Etoile à la cannelle, faite maison|Stelle alla cannella, fatte in casa|77|509|259|142|2110
877|Cake Financier|Cake financier|Cake financier|Cake alla finanziera|79|385|261|111|1840
878|Madeleine (mit Butter)|Madeleine biscuit (with butter)|Madeleine (au beurre)|Dolcetti (Maddalena) (con burro)|18|513|248|73|1920
879|Mailänderli, hausgemacht|Milanese cookie, butter, sweet, homemade|Milanais, fait maison|Milanesini, fatti in casa|77|532|208|71|1800
881|Willisauer Ringli|Biscuit Willisau|Anneau de Willisau|Ciambelline di Willisau|77|875|6|55|1620
882|Zuger Kirschtorte|Cherry pie from Zug|Tourte au Kirsch de Zug|Torta al Kirsch di Zugo|79|275|171|58|1280
883|Schwarzwälder Kirschtorte|Black forest cake|Tourte fôret noire|Torta foresta nera|79|225|159|45|1070
884|Petit Beurre mit Schokolade|Peiti Beurre with chocolate, cookie|Petit-beurre au chocolat|Petit Beurre con cioccolato|77|638|213|77|2020
887|Tirolercake|Tyrolese cake|Cake tyrolien|Cake alla tirolese|79|401|346|89|2140
888|Kokosmakrone, hausgemacht|Coco macaroon, homemade|Macaron à la noix de coco, fait maison|Dolcetti al cocco, fatti in casa|77|351|389|69|2280
889|Schokoladencake/ -gugelhopf/ -muffin, hausgemacht|Chocolate cake/ ring cake/ -muffin|Kouglof/ Cake/  Muffin au chocolat|Torta/ Ciambellone/ Muffin al cioccolato|79|473|219|81|1770
892|Sorbet, Frucht|Sorbet, fruit|Sorbet, aux fruits|Sorbetto, alla frutta|80|321|0|2|581
893|Wassereis|Water ice|Glace à l'eau|Ghiacciolo|80|220|0|0|375
897|Weizenstärke|Wheat starch|Amidon de blé|Amido di frumento|19|858|1|4|1480
898|Marmorkuchen|Marble cake|Cake marbré|Cake marmorizzato|79|426|171|74|1490
901|Cake, nature "Gleichschwer", hausgemacht|Butter cake|Gateau au beurre|Torta al burro|79|447|247|69|1800
902|Engadiner Nusstorte|Nut tart from Engadin|Gateau au noix d' Engadine|Torta di noci engadinese|79|499|277|70|2010
903|Haselnusskeks|Hazelnut cookie|Biscuits aux noisettes|Biscotti alle nocciole|77|474|277|67|1970""",
    """904|Blätterteig, hausgemacht (Butter), ungebacken|Puff pastry, home-made (with butter), raw|Pâte feuillettée, faite maison (au beurre), crue|Pasta sfoglia, fatta in casa (al burro), cruda|81|294|247|52|1510
905|Blätterteig, hausgemacht (mit pflanzlichem Fett), ungebacken|Puff pastry, home-made (with vegetable fat), raw|Pâte feuilletée, faite maison (avec graisse végétale), crue|Pasta sfoglia, fatta in casa (con grasso vegetale), cruda|81|293|232|52|1450
906|Kuchenteig (mit pflanzlichem Fett), ungebacken|Cake dough (with vegetable fat), raw|Pâte à gâteau brisée (à la graisse végétale), crue|Pasta per torta (con grasso vegetale), cruda|81|381|235|66|1640
907|Pizzateig (mit Olivenöl), ungebacken|Pizza doug ( with olive oil), raw|Pâte à pizza (à l'huile d'olive), crue|Pasta per pizza (con grasso vegetale), cruda|81|412|36|70|967
909|Mürbeteig (mit pflanzlichem Fett), süss, ungebacken|Short pastry base (with vegetable fat), sweet, raw|Pâte brisée sucrée (avec graisse végétale), crue|Pasta frolla (con grasso vegetale), dolce, cruda|81|467|199|64|1650
910|Hefeteig (mit Butter), süss, ungebacken|Yeast dough (with butter), sweet, raw|Pâte lévée (avec beurre), sucrée, crue|Pasta lievitata (con burro), dolce, cruda|81|432|111|87|1310
911|Zimt|Cinnamon|Cannelle|Cannella|54|560|32|39|1330
913|Nussgipfel aus Blätterteig|Croissant filled with nuts, puff pastry|Croissant aux noisettes, pâte feuilletée|Cornetto alle nocciole, pasta sfoglia|18|362|269|68|1750
914|Nussgipfel aus Hefeteig|Croissant filled with nuts, yeast dough|Croissant aux noisette, pâte levée|Cornetto alle nocciole, pasta lievitata|18|419|126|77|1330
915|Nussschnecke aus Hefeteig|Nut roll with yeast dough|Escargot aux noisettes, pâte levée|Lumaca alle nocciole, pasta lievitata|18|549|187|122|1860
916|Rüeblitorte|Cake with carrots|Gateau aux carottes|Torta di carote|79|258|164|111|1270
917|Spitzbube (Mürbeteiggebäck mit Konfitüre)|Rascal (Shortbread cookie with jam)|Coquin (sablés à la confiture)|Discoletto (Frollini alla marmellata)|18|603|256|58|2090
918|Knäckebrot, Vollkorn|Crispbread, wholemeal|Pain croustillant, complet|Pane croccante (Knäckebrot), integrale|69|579|17|120|1370
919|Knäckebrot, Vollkorn mit Sesam|Crispbread, wholemeal, with sesame|Pain croustillant, complet, au sésame|Pane croccante (Knäckebrot), integrale, con semi di sesamo|69|524|69|131|1490
920|Knäckebrot, Vollkorn mit Leinsamen|Crispbread, wholemeal, with linseeds|Pain croustillant, complet, aux graines de lin|Pane croccante (Knäckebrot), integrale, con semi di lino|69|524|58|129|1450
924|Crèmeschnitte|Cream slice|Mille-feuille|Millefoglie|18|288|188|41|1260
928|Blätterteigstängel|Puff pastry sticks|Flûte feuilletée|Bastoncini di pasta sfoglia|82|404|329|71|2040
929|Zwieback, Vollkorn|Rusk wholemeal|Biscotte complète|Zwieback|69|612|91|175|1740
930|Zwieback|Rusk|Biscotte|Zwieback|69|746|78|116|1780
932|Mais-Chips (Apérogebäck)|Tortilla chips, corn-based|Chips de maïs|Chips di mais|83|560|272|78|2130
938|Hirseflocken, Vollkorn|Millet, wholemeal flakes|Millet, flocons complets|Fiocchi di miglio, integrali|17|688|39|106|1520
939|Weizenflocken, Vollkorn|Wheat wolemeal flakes|Blé, flocons complets|Fiocchi di frumento, integrali|17|596|18|135|1420
940|Cornflakes|Cornflakes|Cornflakes|Cornflakes|84|815|12|76|1590
942|Müeslimischung, Getreideflocken mit Früchten und Nüssen, gezuckert|Mueslimix, cereal with fruits and nuts, sweetened|Mélange pour muesli, flocons de céréales avec fruits et fruits à coque, sucré|Miscela per muesli, fiocchi misti con frutta e noci, zuccherata|84|623|56|114|1540
943|Müeslimischung, Getreideflocken mit Früchten und Nüssen, ungesüsst|Müeslimix, cereal with fruits and nuts, unsweetened|Mélange pour muesli, flocons de céréales avec fruits et fruits à coque, non sucré|Miscela per muesli, fiocchi misti con frutta e noci, senza zucchero|84|574|83|113|1560
944|Knuspermüeslimischung mit Nüssen and Samen, gezuckert|Mueslimix, crunchy with nuts and seeds, sweetened|Mélange pour muesli croquant, avec fruits à coque et graines oléagineuses, sucré|Miscela per muesli croccante, con noci e semi, zuccherata|84|562|162|113|1810
945|Knuspermüeslimischung mit Früchten, gezuckert|Mueslimix, crunchy with fruits, sweetened|Mélange pour muesli croquant, avec fruits, sucré|Miscela per muesli croccante, con frutta, zuccherata|84|600|151|87|1790
948|Knuspermüeslimischung mit Schokolade|Mueslimix, crunchy with chocolate|Mélange pour muesli croquant, avec chocolat|Miscela per muesli croccante, con cioccolato|84|590|174|90|1860
950|Cracker, Salzgebäck, Apérogebäck|Cracker, salty snacks|Crackers, biscuits salés|Cracker, salatini, salatini da aperitivo|85|663|159|92|1890
951|Gummibonbon mit Fruchtessenz|Jelly babies with fruit essence|Bonbon gélifié à l'arome de fruit|Caramella gommosa all'aroma di frutta|86|786|0|66|1450
952|Hartkaramellen, Hartbonbons|Hard caramels|Bonbon dur|Caramella dura|86|950|3|5|1630
953|Rahmkaramellen|Candy, toffee|Caramel mou à la crème|Caramella alla panna|86|793|36|4|1490
954|Weichkaramellen, Bonbons|Soft caramel candies|Caramel mou|Caramella morbida|86|711|172|21|1880
960|Schokoladenpulver|Chocolate powder|Chocolat en poudre|Cioccolato in polvere|16|713|78|53|1680
978|Kakaopulver, entölt, ohne Zucker|Cocoa powder, deoiled, without sugar|Cacao en poudre, dégraissé, non sucré|Cacao in polvere, deoliato, senz zucchero|16|196|120|248|1430
983|Kaffee löslich, Pulver|Coffee, instant, powder|Café soluble, poudre|Caffè solubile, in polvere|87|426|0|112|1190
986|Passionsfrucht, roh|Passion fruit, fresh|Fruit de la passion, cru|Frutto della passione, crudo|25|109|30|21|426
987|Preiselbeere, roh|Cranberry, fresh|Airelle rouge, crue|Mirtillo rosso (cranberry), crudo|25|62|5|3|153
994|Kaffee, schwarz, ungezuckert|Coffee, black, no sugar added|Café, noir, non sucré|Caffè, nero, non zuccherato|87|3|0|1|7
995|Sojamehl, vollfett|Soya flour, full fat|Farine de soja, entière|Farina di soia integrale (intera)|19|173|224|408|1960""",
    """996|Sojamehl, entfettet|Soya flour, defatted|Farine de soja, dégraissée|Farina di soia, sgrassata|19|75|12|515|1240
1002|Karotte, gedämpft (ohne Zugabe von Salz)|Carrot, steamed (without addition of salt)|Carotte, à la vapeur (sans adjonction de sel)|Carota, al vapore (senza aggiunta di sale)|41|80|4|7|186
1003|Aubergine, gedünstet (ohne Zugabe von Fett und Salz)|Eggplant, stewed (without addition of fat and salt)|Aubergine, à l'étuvée (sans adjonction de graisse ni de sel)|Melanzane, stufate (senza aggiunta di grassi o sale)|41|28|2|13|101
1004|Blumenkohl, gedämpft (ohne Zugabe von Salz)|Cauliflower, steamed (without addition of salt)|Chou-fleur, à la vapeur (sans adjonction de sel)|Cavolfiore, al vapore (senza aggiunta di sale)|41|21|7|18|109
1005|Broccoli, gedämpft (ohne Zugabe von Salz)|Broccoli, steamed (without addition of salt)|Brocoli, à la vapeur (sans adjonction de sel)|Broccoli, al vapore (senza aggiunta di sale)|41|29|5|33|149
1006|Chicorée, gedämpft (ohne Zugabe von Salz)|Chicory, steamed (without addition of salt)|Endive, à la vapeur (sans adjonction de sel)|Cicoria belga, al vapore (senza aggiunta di sale)|41|28|2|11|82
1007|Chinakohl, gedünstet (ohne Zugabe von Fett und Salz)|Chinese cabbage, stewed (without addition of fat and salt)|Chou de Chine, à l'étuvée (sans adjonction de graisse ni de sel)|Cavolo cinese, stufato (senza aggiunta di grasso e sale)|41|12|2|13|59
1008|Fenchel, gedämpft (ohne Zugabe von Salz)|Fennel, steamed (without addition of salt)|Fenouil, à la vapeur (sans adjonction de sel)|Finocchio, al vapore (senza aggiunta di sale)|41|25|4|10|92
1009|Bohne, grün, gedämpft (ohne Zugabe von Salz)|Green bean, steamed (without addition of salt)|Haricot (vert), à la vapeur (sans adjonction de sel)|Fagiolini verdi, al vapore (senza agigunta di sale)|41|43|2|20|140
1010|Erbse, grün, gedämpft (ohne Zugabe von Salz)|Green pea, steamed (without addition of salt)|Petit-pois, à la vapeur (sans adjonction de sel)|Piselli, verdi, al vapore (senza aggiunta sale)|41|125|8|76|417
1011|Erbse (Konserve), aufgewärmt (ohne Zugabe von Salz)|Green peas (canned), heated (without addition of salt)|Petit-pois (conserve), réchauffé (sans adjonction de sel)|Piselli (conserva), riscaldati (senza aggiunta di sale)|41|131|8|49|374
1012|Kefe, gedämpft (ohne Zugabe von Salz)|Sugar pea, steamed (without addition of salt)|Pois mange-tout, à la vapeur (sans adjonction de sel)|Taccole, al vapore (senza aggiunta di sale)|41|69|3|41|219
1013|Knollensellerie, gedämpft (ohne Zugabe von Salz)|Celeriac, steamed|Céleri-rave, à la vapeur (sans adjonction de sel)|Sedano rapa, al vapore (senza aggiunta di sale)|41|40|3|14|134
1014|Kohlrabi, gedämpft (ohne Zugabe von Salz)|Kohlrabi, steamed (without addition of salt)|Chou-pomme, à la vapeur (sans adjonction de sel)|Cavolo rapa, al vapore (senza aggiunta di sale)|41|39|2|20|119
1015|Lauch, gedünstet (ohne Zugabe von Fett und Salz)|Leek, stewed (without addition of fat and salt)|Poireau, à l'étuvée (sans adjonction de graisse ni de sel)|Porro, stufato (senza aggiunta di sale)|41|42|2|21|141
1016|Mangold, gedämpft (ohne Zugabe von Salz)|Swiss chard, steamed (without addition of salt)|Bette, à la vapeur (sans adjonction de sel)|Bietola, al vapore (senza aggiunta di sale)|41|20|3|13|83
1017|Peperoni, grün, gedünstet (ohne Zugabe von Fett und Salz)|Bell pepper, green, stewed (without addition of fat and salt)|Poivron, vert, à l'étuvée (sans adjonction de graisse ni de sel)|Peperone, verde, stufato (senza aggiunta di sale)|41|37|4|11|113
1018|Peperoni, rot, gedünstet (ohne Zugabe von Fett und Salz)|Bell pepper, red, stewed (without addition of fat and salt)|Poivron, rouge, à l'étuvée (sans adjonction de graisse ni de sel)|Peperone, rosso, stufato (senza aggiunta di sale)|41|72|1|11|163
1019|Rande, gedämpft (ohne Zugabe von Salz)|Beetroot, steamed (without addition of salt)|Betterave rouge, à la vapeur (sans adjonction de sel)|Barbabietola, al vapore (senza aggiunta di sale)|41|100|4|20|238
1020|Kürbis, gedämpft (ohne Zugabe von Salz)|Pumpkin, steamed (without addition of salt)|Courge, à la vapeur (sans adjonction de sel)|Zucca, al vapore (senza aggiunta di sale)|41|47|1|11|123
1021|Rosenkohl, gedämpft (ohne Zugabe von Salz)|Brussel sprouts, steamed (without addition of salt)|Chou de Bruxelles, à la vapeur (sans adjonction de sel)|Cavolini di Bruxelles, al vapore (senza aggiunta di sale)|41|30|4|36|155
1022|Rotkohl, gedünstet (ohne Zugabe von Fett und Salz)|Red cabbage, stewed (without addition of fat and salt)|Chou rouge, à l'étuvée (sans adjonction de graisse ni de sel)|Cavolo rosso, stufato (senza aggiunta di sale)|41|37|2|10|104
1023|Schwarzwurzel, gedämpft (ohne Zugabe von Salz)|Black salsify, steamed (without addition of salt)|Salsifis noir, à la vapeur (sans adjonction de sel)|Scorzonera, al vapore (senza aggiunta di sale)|41|22|3|15|230
1024|Spargel (weiss und grün), gedämpft (ohne Zugabe von Salz)|Asparagus (white or green), steamed (without addition of salt)|Asperge (blanche ou verte), à la vapeur (sans adjonction de sel)|Asparago (bianco o verde), al vapore (senza aggiunta di sale)|41|27|3|20|104
1025|Spinat, gedämpft (ohne Zugabe von Salz)|Spinach, steamed (without addition of salt)|Épinard, à la vapeur (sans adjonction de sel)|Spinaci, al vapore (senza aggiunta di sale)|41|16|8|33|129
1026|Stangensellerie, gedämpft (ohne Zugabe von Salz)|Celery, steamed (without addition of salt)|Céleri branche, à la vapeur (sans adjonction de sel)|Sedano verde, al vapore (senza aggiunta di sale)|41|24|2|6|77
1027|Tomate, gedünstet (ohne Zugabe von Fett und Salz)|Tomato, stewed (without addition of fat and salt)|Tomate, à l'étuvée (sans adjonction de graisse ni de sel)|Pomodoro, stufato (senza aggiunta di grasso e sale)|41|40|3|11|110
1028|Weisskohl, gedämpft (ohne Zugabe von Salz)|White cabbage, steamed (without addition of salt)|Chou blanc, à la vapeur (sans adjonction de sel)|Cavolo bianco, al vapore (senza aggiunta di grasso e sale)|41|44|6|13|144""",
    """1029|Weisskohl, gedünstet (ohne Zugabe von Fett und Salz)|White cabbage, stewed (without addition of fat and salt)|Chou blanc, à l'étuvée (sans adjonction de graisse ni de sel)|Cavolo bianco, stufato (senza aggiunta di sale)|41|46|6|14|153
1030|Wirz, gedämpft (ohne Zugabe von Salz)|Savoy cabbage, steamed (without addition of salt)|Chou frisé, à la vapeur (sans adjonction de sel)|Verza, stufata (senza aggiunta di sale)|41|29|1|19|109
1031|Zucchetti, gedünstet (ohne Zugabe von Fett und Salz)|Zucchini, stewed (without addition of fat and salt)|Courgette, à l'étuvée (sans sel ni graisse)|Zucchina, stufata (senza aggiunta di grassi e sale)|41|22|3|15|85
1032|Mais, gedämpft (ohne Zugabe von Salz)|Sweet corn, steamed|Maïs doux, à la vapeur (sans adjonction de sel)|Mais dolce, stufato (senza aggiunta di sale)|41|136|19|35|388
1033|Zuckermais (Konserve), aufgewärmt (ohne Zugabe von Salz)|Sweet corn (canned), heated (without addition of salt)|Maïs doux  (conserve), réchauffé (sans adjonction de sel)|Mais dolce, conserva, riscaldato (senza aggiunta di sale)|41|186|17|31|450
1034|Erbsen und Karotten (Konserve), aufgewärmt (ohne Zugabe von Salz)|Green peas and carrots (canned), heated (without addition of salt)|Petits-pois et carottes, réchauffés (sans adjonction de sel)|Piselli e carote, (conserva), riscaldati (senza aggiunta di sale)|41|98|6|43|294
1035|Zwiebel, gedünstet (ohne Zugabe von Fett und Salz)|Onion, stewed (without addition of fat and salt)|Oignon, à l'étuvée (sans adjonction de graisse ni de sel)|Cipolla, stufata (senza aggiunta di grasso e sale)|41|70|7|12|183
1036|Zwiebel, geröstet (ohne Zugabe von Fett und Salz)|Onion, roasted, brown (without addition of fat and salt)|Oignon, grillé (sans adjonction de graisse ni de sel)|Cipolla, arrostita (senza aggiunta di grasso e sale)|41|149|15|26|388
1037|Champignon, gedünstet (ohne Zugabe von Fett und Salz)|Mushroom, stewed (without addition of fat and salt)|Champignon de Paris, à l'étuvée (sans adjonction de graisse ni de sel)|Champignon, stufato (senza aggiunta di grasso e sale)|28|12|3|42|122
1038|Eierschwamm, gedünstet (ohne Zugabe von Fett und Salz)|Chanterelle, stewed (without addition of fat and salt)|Chanterelle, à l'étuvée (sans adjonction de graisse ni de sel)|Gallinaccio, stufato (senza aggiunta di grasso e sale)|28|2|6|26|115
1039|Morchel, gedünstet (ohne Zugabe von Fett und Salz)|Morel, stewed (without addition of fat and salt)|Morille, à l'étuvée (sans adjonction de graisse ni de sel)|Spugnole, stufate  (senza aggiunta di sale)|28|6|4|28|139
1040|Steinpilz, gedünstet (ohne Zugabe von Fett und Salz)|Edible boletus, stewed (without addition of fat and salt)|Bolet, à l'étuvée (sans adjonction de graisse ni de sel)|Fungo porcino, stufato (senza aggiunta di grasso e sale)|28|6|5|61|190
1041|Dinkelmehl, Ruch, Typ 1100|Spelt, flour "Ruch" (type 1100)|Farine d'épeautre bise, type 1100|Farina di spelta tipo 1100|19|650|22|143|1480
1042|Dinkelmehl, Vollkorn, Typ 1900|Spelt, wholemeal flour (type 1900)|Farine d'épeautre, complète, type 1900|Farina di spelta integrale tipo 1900|19|580|25|150|1450
1043|Dinkelmehl, weiss, Typ 550|Spelt, fine flour (type 550)|Farine d'épeautre blanche, type 550|Farina di spelta bianca tipo 550|19|682|16|133|1480
1044|Mineralwasser Elmer|Mineral water, Elmer|Eau minérale Elmer|Acqua minerale Elmer|7|0|0|0|0
1045|Mineralwasser Acqua Panna|Mineral water, Acqua Panna|Eau minérale Acqua Panna|Acqua minerale Acqua Panna|7|0|0|0|0
1047|Mineralwasser Valser Silence (St. Paulsquelle)|Mineral water, Valser Silence (St. Paulsquelle)|Eau minérale Valser Silence (St. Paulsquelle)|Acqua minerale Valser Silence (St. Paulsquelle)|7|0|0|0|0
1049|Apfel, gedünstet, abgetropft (ohne Zugabe von Zucker)|Apple, stewed, drained (without addition of sugar)|Pomme, cuite,  égouttée (sans adjonction de sucre)|Mele, cotte, sgocciolate (senza aggiunta di zucchero)|53|122|3|3|237
1050|Birne, gedünstet, abgetropft (ohne Zugabe von Zucker)|Pear, stewed, drained (without addition of sugar)|Poire, cuite,  égouttée (sans adjonction de sucre)|Pere, cotte, sgocciolate (senza aggiunta di zucchero)|53|113|4|6|240
1051|Aprikose, gedünstet, abgetropft (ohne Zugabe von Zucker)|Apricot, stewed, drained (without addition of sugar)|Abricot, cuit,  égoutté (sans adjonction de sucre)|Albicocche, cotte, sgocciolate (senza aggiunta di zucchero)|53|90|2|10|189
1052|Kirsche, gedünstet, abgetropft (ohne Zugabe von Zucker)|Cherry, stewed, drained (without addition of sugar)|Cerise, cuite,  égouttée (sans adjonction de sucre)|Ciliegie, cotte, sgocciolate (senza aggiunta di zuccheri)|53|120|5|9|247
1053|Mirabelle, gedünstet, abgetropft (ohne Zugabe von Zucker)|Mirabelle plum, stewed, drained (without addition of sugar)|Mirabelle, cuite,  égouttée (sans adjonction de sucre)|Mirabella (susina gialla), cotta, sgocciolata (senza aggiunta di zucchero)|53|166|2|7|296
1054|Pflaume, gedünstet, abgetropft (ohne Zugabe von Zucker)|Plum, stewed, drained (without addition of sugar)|Prune, cuite, égouttée (sans adjonction de sucre)|Prugne, cotte, sgocciolate (senza aggiunta di zuccheri)|53|101|2|7|203
1055|Quitte, gekocht, abgetropft (ohne Zugabe von Zucker)|Quince, cooked, drained (without addition of sugar)|Coing, cuit, égoutté (sans adjonction de sucre)|Mela cotogna, cotta, sgocciolata (senza aggiunta di zucchero)|53|73|6|5|203
1056|Zwetschge, gedünstet, abgetropft (ohne Zugabe von Zucker)|Prune plum, stewed, drained (without addition of sugar)|Pruneau, cuit, égoutté (sans adjonction de sucre)|Prugne, cotte, sgocciolate (senza aggiunta di zucchero)|53|87|1|7|182
1057|Kartoffel, geschält, gedämpft (ohne Zugabe von Salz)|Potatoe, peeled, steamed (without addition of salt)|Pomme de terre, épluchée, à la vapeur (sans adjonction de sel)|Patate, pelate, al vapore (senza aggiunta di sale)|73|156|1|20|320""",
    """1059|Kichererbse, gekocht (ohne Zugabe von Fett und Salz)|Chickpea, cooked (without addition of fat and salt)|Pois chiche, cuit (sans adjonction de graisse ni de sel)|Ceci, cotti (senza aggiunta di grassi e sale)|26|168|20|73|550
1060|Linse, ganz, gekocht (ohne Zugabe von Fett und Salz)|Lentil, whole, cooked (without addition of fat and salt)|Lentille, entière, cuite (sans adjonction de graisse ni de sel)|Lenticchie, intere, cotte (senza aggiunta di grassi e sale)|26|135|5|88|467
1061|Sojabohne, gekocht (ohne Zugabe von Fett und Salz)|Soybean, cooked (without addition of fat and salt)|Fève de soja, cuite (sans adjonction de graisse ni de sel)|Fagiolo di soia, cotto (senza aggiunta di grassi o sale)|26|33|73|150|652
1062|Teigwaren mit Ei, gekocht im Salzwasser (unjodiert)|Pasta with egg, cooked in salted water (uniodised)|Pâtes alimentaires aux oeufs, cuites à l'eau salée (sel non iodé)|Pasta all'uovo, cotta in acqua salata (sale non iodato)|68|250|11|50|559
1063|Teigwaren ohne Ei, gekocht im Salzwasser (unjodiert)|Pasta egg-free, cooked in salted water (uniodised)|Pâtes alimentaires sans oeufs, cuites à l'eau salée (sel non iodé)|Pasta, cotta in acqua salata (sale non iodato)|68|312|6|59|670
1064|Teigwaren ohne Ei, Vollkorn, gekocht im Salzwasser (unjodiert)|Wholemeal pasta egg-free, cooked in salted water (uniodised)|Pâtes alimentaires au blé complet, cuites à l'eau salée (sel non iodé)|Pasta integrale, cotta in acqua salata (sale non iodato)|68|268|12|59|641
1065|Reis parboiled, gekocht in Salzwasser (unjodiert)|Rice parboiled, cooked in salted water (uniodised)|Riz parboiled, cuit à l'eau salée (sel non iodé)|Riso tipo parboiled, bollito in acqua salata (sale non iodato)|31|267|3|25|514
1066|Reis poliert, gekocht in Salzwasser (unjodiert)|Rice polished, cooked in salted water (uniodised)|Riz blanc, cuit à l'eau salée (sel non iodé)|Riso raffinato, bollito in acqua salata (sale non iodato)|31|258|3|25|495
1067|Reis unpoliert, gekocht in Salzwasser (unjodiert)|Rice unpolished, cooked in salted water (uniodised)|Riz complet, cuit à l'eau salée (sel non iodé)|Riso integrale, bollito in acqua salata (sale non iodato)|31|270|11|28|562
1068|Sonnenblumenöl HO (high oleic), raffiniert|Sunflower oil HO (high oleic), refined|Huile de tournesol HO, raffinée|Olio di girasole HO, raffinato|30|0|1000|0|3700
1069|Rapsöl HOLL (high oleic, low linolenic)|Rapeseed oil HOLL (high oleic, low linolenic)|Huile de colza HOLL (high oleic, low linolenic)|Olio di colza HOLL (high oleic, low linolenic)|30|0|1000|0|3700
1070|Hühnerei, ganz, festgekocht|Chicken egg, whole, hard boiled|Oeuf de poule, entier, cuit dur|Uovo di gallina, intero, cotto, sodo|23|3|109|140|648
1071|Kalb, Brust, gekocht (ohne Zugabe von Fett und Salz)|Veal, breast, cooked (without addition of fat and salt)|Veau, poitrine, cuite (sans adjonction de graisse ni de sel)|Vitello, petto, cotto (senza aggiunta di grassi e sale)|0|0|155|235|975
1072|Rind, Brust, gekocht (ohne Zugabe von Fett und Salz)|Beef, breast, cooked (without addition of fat and salt)|Boeuf, poitrine, cuite (sans adjonction de graisse ni de sel)|Manzo, petto, cotto (senza aggiunta di grassi e sale)|2|0|156|283|1060
1073|Kalb, Schulter, Braten, im Ofen gebraten (ohne Zugabe von Fett und Salz)|Veal, shoulder, roast in oven (without addition of fat and salt)|Veau, épaule, rôti, cuit au four (sans adjonction de graisse ni de sel)|Vitello, arrosto di spalla, cotto al forno (senza aggiunta di grassi e sale)|0|0|52|286|678
1074|Rind, Schulter, Braten "rare", im Ofen gebraten (ohne Zugabe von Fett und Salz)|Beef, shoulder, rare roast in oven (without addition of fat and salt)|Boeuf, épaule, rôtie au four, saignant (sans adjonction de graisse ni de sel)|Manzo, spalla, arrostita al forno, cottura al sangue (senza aggiunta di grassi o sale)|2|0|33|263|570
1075|Rind, Schulter, Braten "medium", im Ofen gebraten (ohne Zugabe von Fett und Salz)|Beef, shoulder, medium roast in oven (without addition of fat and salt)|Boeuf, épaule, rôtie au four "à point" (sans adjonction de graisse ni de sel)|Manzo, spalla, arrostita al forno, cottura media (senza aggiunta di grassi o sale)|2|0|36|285|617
1076|Rind, Schulter, Braten "well done", im Ofen gebraten (ohne Zugabe von Fett und Salz)|Beef, shoulder, well done roast in oven (without addition of fat and salt)|Boeuf, épaule, rôtie au four "bien cuit" (sans adjonction de graisse ni de sel)|Manzo, spalla, arrostita al forno, ben cotta (senza aggiunta di grassi o sale)|2|0|42|331|717
1077|Schwein, Schulter, Braten "medium", im Ofen gebraten (ohne Zugabe von Fett und Salz)|Pork, chuck, medium, roast in oven (without addition of fat and salt)|Porc, épaule, rôtie au four "à point" (sans adjonction de graisse ni de sel)|Maiale, spalla, arrostita al forno, cottura media (senza aggiunta di grassi o sale)|3|0|93|296|846
1079|Schwein, Schulter, Braten "well done", im Ofen gebraten (ohne Zugabe von Fett und Salz)|Pork, chuck, well done, roast in oven (without addition of fat and salt)|Porc,  épaule, rôtie au four "bien cuit"  (sans adjonction de graisse ni de sel)|Maiale, spalla, arrostita al forno, ben cotta (senza aggiunta di grassi o sale)|3|0|102|325|928
1080|Kalbsbratwurst|Sausage, veal|Saucisse de veau|Salsiccia di vitello|66|12|192|125|943
1081|Cervelat|Cervelat (Swiss sausage)|Cervelas|Cervelat|66|5|215|134|1030
1082|Wienerli|Wienerli (Swiss sausage)|Saucisse de Vienne|Salsiccia viennese|66|6|204|139|1000
1083|Lyoner|Lyoner sausage|Saucisse de Lyon|Salsiccia di Lione|66|5|218|115|1010
1084|Fleischkäse|Luncheon meat|Fromage d'Italie|Fleischkäse (pasticcio di carne)|66|14|223|125|1060
1085|Schweinsbratwurst|Pork sausage (Schweinsbratwurst)|Saucisse à rôtir de porc|Salsiccia da arrostire di maiale|58|5|188|162|980
1086|Schweinswurst|Pork sausage (Schweinswurst)|Saucisse de porc|Salsiccia di maiale|66|5|224|162|1110
1087|Minipic Würstchen|Minipic sausage|Saucisse type Minipic|Salsiccette Minipic|58|8|391|261|1900""",
    """1088|Saucisson vaudois|Sausage Vaudois|Saucisson vaudois|Salsiccia vodese|58|2|323|165|1480
1089|Salsiz|Salsiz sausage|Salsiz|Salsiz|58|0|349|252|1720
1090|Landjäger|Landjäger sausage|Gendarme|Landjäger (salamino affumicato)|58|0|427|266|2030
1091|Salami|Salami|Salami|Salame|58|0|301|241|1520
1092|Geflügellyoner|Lyoner sausage (poultry)|Charcuterie  de volaille|Lioner di pollo|66|9|164|135|852
1093|Cotto (Fleischerzeugnis)|Cotto (meat product)|Cotto (produit à base de viande)|Cotto|57|6|31|157|392
1094|Salami (Billiglinie)|Salami "budget" type|Salami (ligne budget)|Salame (linea economica)|58|0|371|220|1750
1095|Mineralwasser Valais (Montis)|Mineral water, Valais (Montis)|Eau minérale Valais (Montis)|Acqua minerale Valais (Montis)|7|0|0|0|0
1096|Mineralwasser Appenzell (Gontenbad)|Mineral water, Appenzell (Gontenbad)|Eau minérale Appenzell (Gontenbad)|Acqua minerale Appenzell (Gontenbad)|7|0|0|0|0
1098|Fisch (Durchschnitt), roh|Fish (average), raw|Poisson (moyenne), cru|Pesce (media), crudo|88|0|53|191|520
1099|Krustentiere (Durchschnitt), roh|Shellfish (average), raw|Crustacés (moyenne), crus|Crostaceo (media), crudi|62|4|11|181|354
1100|Geflügelfleisch (Durchschnitt exkl. Innereien), roh|Poultry (average excluding offal), raw|Viande de volaille (moyenne sans abats), crue|Carne di pollame (media, senza interiora), cruda|6|1|53|216|564
1101|Plätzli (Durchschnitt aus Rind, Kalb, Schwein, Geflügel), roh|Escalope (average of beef, veal, pork, poultry), raw|Escalope (moyenne de veau, boeuf, porc, poulet), crue|Fettina (media di vitello, manzo, maiale, pollo), cruda|89|2|21|226|464
1102|Schweinefleisch (Durchschnitt exkl. Innereien, Kotelett, Haxe), roh|Pork (average excluding offal, chop, knuckle), raw|Viande de porc (moyenne sans abats ni côtelette ni pied), crue|Carne di maiale (media, senza interiora, cotoletta, stinco), cruda|3|0|83|214|671
1103|Rindfleisch (Durchschnitt exkl. Innereien, Rippensteak), roh|Beef (average excluding offal, chop), raw|Viande de bœuf (moyenne sans abats ni côte), crue|Carne di manzo (media, senza interiora e costine), cruda|2|0|57|214|574
1104|Geschnetzeltes (Durchschnitt aus Rind, Kalb, Schwein, Geflügel), roh|Meat, chopped (average of beef, veal, pork, poultry), raw|Viande émincée (moyenne de veau, boeuf, porc, volaille), crue|Spezzatino (media di manzo, vitello, maiale e pollame), crudo|89|2|23|225|469
1105|Gehacktes (Durchschnitt aus Rind, Kalb, Schwein, Poulet), roh|Minced meat (average of beef, veal, pork, chicken), raw|Viande hachée (moyenne de veau, boeuf, porc, poulet), crue|Carne tritata (media di manzo, vitello, maiale e pollo), cruda|89|0|114|201|763
1106|Kalbfleisch (Durchschnitt exkl. Innereien, Kotelett), roh|Veal (average excluding offal, chop), raw|Viande de veau (moyenne sans abats ni côtelette), crue|Carne di vitello (media, escluse interiora e la cotoletta), cruda|0|0|48|211|536
1107|Kotelett (Durchschnitt aus Kalb, Schwein, Lamm), roh|Chop (average of veal, pork, lamb), raw|Côtelette (moyenne de veau, porc, agneau), crue|Costoletta (media di vitello, maiale e agnello), cruda|89|0|102|213|740
1108|Geflügelfleisch ohne Haut (Durchschnitt exkl. Innereien), roh|Poultry without skin (average excluding offal), raw|Viande de volaille sans peau (moyenne sans abats), crue|Carne di pollame senza pelle (media), cruda|6|1|25|229|482
1109|Geflügelfleisch mit Haut (Durchschnitt), roh|Poultry with skin (average), raw|Viande de volaille avec peau (moyenne), crue|Carne di pollame con pelle (media), cruda|6|0|90|200|673
1110|Lamm/Schaf (Durchschnitt exkl. Innereien, Kotelett), roh|Lamb (average excluding offal, chop), raw|Agneau/mouton (moyenne sans abats ni côtelette), cru|Agnello (media, senza interiora e cotoletta), crudo|1|0|61|205|574
1111|Fleisch (Durchschnitt exkl. Innereien), roh|Meat (average excluding offal), raw|Viande (moyenne sans abats), crue|Carne (in media, senza interiora), cruda|89|0|60|215|589
1112|Brühwürste geräuchert (Durchschnitt)|Cooked smoked sausages (average)|Produits de charcuterie échaudés, fumés (moyenne)|Salsiccia da cuocere affumicata (media)|66|5|212|140|1030
1113|Brühwürste ungeräuchert (Durchschnitt)|Cooked sausages not smoked (average)|Produits de charcuterie échaudés, non fumés (moyenne)|Salsiccia da cuocere non affumicata (media)|66|8|215|133|1040
1114|Rohwürste/Dauerwürste (Durchschnitt)|Raw sausages (average)|Saucisses crues (moyenne)|Salsiccia cruda (media)|58|2|392|222|1830
1115|Rohwürste mit abgebrochener Reifung (Durchschnitt)|Raw sausages with interrupted maturation (average)|Saucisses crues avec maturation interrompue (moyenne)|Salsiccia cruda con maturazione troncata (in media)|58|7|265|176|1290
1116|Kochwürste (Durchschnitt)|Cooked sausages (average)|Produits de charcuterie à chair cuite (moyenne)|Salsiccia da cuocere (media)|57|14|188|150|978
1117|Rohpökelwaren (Durchschnitt)|Raw cured meat raw (average)|Produits de salaison crus (moyenne)|Carne salmistrata cruda (media)|58|4|127|310|1010
1118|Kochpökelware (Durchschnitt)|Cooked cured meat (average)|Produits de salaison cuits (moyenne)|Carne salmistrata da cuocere (media)|57|7|156|198|926
1119|Beeren (Durchschnitt), roh|Berries (average), raw|Baie (moyenne), crue|Bacche (media), crude|25|70|5|9|181
1120|Früchte (Durchschnitt), getrocknet|Fruit (average), dried|Fruit (moyenne), séché|Frutta (media), secca|29|605|11|25|1180
1121|Cappuccino (ohne Schokoladenpulver), ungezuckert|Cappuccino (without chocolate powder), no sugar added|Cappuccino (sans poudre de chocolat), non sucré|Cappuccino (senza polvere di cioccolato), non zuccherato|90|29|25|20|179
1122|Beeren (Durchschnitt), gekocht (ohne Zugabe von Zucker)|Berries (average), cooked (without addition of sugar)|Baie (moyenne), cuite (sans adjonction de sucre)|Bacche (media), cotte (senza aggiunta di zucchero),|53|59|5|9|158
1123|Früchte (Durchschnitt), roh|Fruits, raw (average)|Fruit (moyenne), cru|Frutta (media), cruda|25|115|3|7|235""",
    """1124|Früchte (Durchschnitt), gekocht (ohne Zugabe von Zucker)|Fruits (average), cooked (without addition of sugar)|Fruit (moyenne), cuit (sans adjonction de sucre)|Frutta (media), cotta (senza aggiunta di zucchero)|53|101|3|6|212
1125|Wildfleisch (Durchschnitt), roh|Game meat (average), raw|Gibier (moyenne), cru|Selvaggina (media), cruda|4|0|32|211|479
1126|Zitrusfrüchte (Durchschnitt), roh|Citrus fruits (average), raw|Agrume (moyenne), cru|Agrumi (media), crudi|25|75|3|8|168
1127|Blattsalat (Durchschnitt), roh|Leafy salad (average), raw|Salade verte (moyenne), crue|Lattuga (media), crude|24|16|3|13|69
1128|Pilz (Durchschnitt), roh|Mushroom (average), raw|Champignons (moyenne), crus|Funghi (media), crudi|28|10|3|36|108
1129|Pilz (Durchschnitt), gedünstet (ohne Zugabe von Fett und Salz)|Mushroom (average), stewed (without addition of fat and salt)|Champignons (moyenne), à l'étuvée (sans adjonction de graisse ni de sel)|Funghi (media), cotti  (senza aggiunta di grasso e sale)|28|12|3|41|124
1130|Fruchtsaft (Durchschnitt), ungezuckert|Fruit juice (average), no sugar added|Jus de fruit, non sucré (moyenne)|Succo di frutta, senza aggiunta di zucchero (media)|49|108|1|4|198
1131|Fruchtsaft-Schorle (Durchschnitt, 60% Saft - 40% Wasser), ungezuckert|Fruit juice diluted (average, 60% juice - 40% water), no sugar added|Jus de fruit dilué (60% jus - 40 % eau), non sucré (moyenne)|Succo di frutta diluito (media), senza aggiunta di zuccheri (60% succo, 40% acqua)|91|65|1|3|119
1132|Sirup zubereitet (verdünnt im Verhältnis 1:5.5)|Syrup, ready to drink (dilution 1:5.5)|Sirop preparé (dilué en proportion 1:5.5)|Sciroppo pronto (diluito di regola 1:5.5)|42|136|0|0|233
1133|Hülsenfrüchte (Durchschnitt), getrocknet|Legumes/Pulses, (average) dried|Légumineuses (moyenne), sèches|Legumi (media), secchi|26|377|49|251|1410
1134|Hülsenfrüchte (Durchschnitt), gekocht (ohne Zugabe von Fett und Salz)|Legumes/Pulses (average), cooked (without addition of fat and salt)|Légumineuses (moyenne), cuites (sans adjonction de sel ni de graisse)|Legumi (media), cotti (senza aggiunta di grassi e sale)|26|140|19|96|534
1135|Mehl (Durchschnitt)|Flour (average)|Farine (moyenne)|Farina (media)|19|688|14|120|1460
1136|Mehl, hell (Durchschnitt)|Flour, white and semi-white (average)|Farine claire (moyenne)|Farina bianca (media)|19|697|13|120|1460
1152|Gemüse (Durchschnitt), roh|Vegetables (average), raw|Légumes (moyenne), crus|Verdura (media), cruda|24|43|3|13|123
1161|Wurzel- und Knollengemüse (Durchschnitt), gekocht (ohne Zugabe von Fett und Salz)|Root and tuber vegetables (average), boiled (without addition of fat and salt)|Légumes racines et tubercules (moyenne), cuits (sans adjonction de graisse ni de sel)|Verdura, tuberi e radici (media), cotta (senza aggiunta di grasso e sale)|41|65|3|8|159
1162|Wurzel- und Knollengemüse (Durchschnitt), gedämpft (ohne Zugabe von Salz)|Root and tuber vegetables (average), steamed (without addition of salt)|Légumes racines et tubercules (moyenne), à la vapeur (sans adjonction de sel)|Verdura, tuberi e radici (media), al vapore (senza aggiunta di sale)|41|73|4|9|176
1163|Wurzel- und Knollengemüse (Durchschnitt), gedünstet (ohne Zugabe von Fett und Salz)|Root and tuber vegetables (average), stewed (without addition of fat and salt)|Légumes racines et tubercules (moyenne), à l'étuvée (sans adjonctions de graisse ni de sel)|Verdura, tuberi e radici (media), stufata (senza aggiunta di grasso e sale)|41|63|3|8|153
1164|Blattgemüse (Durchschnitt exkl. Salate), gekocht (ohne Zugabe von Salz und Fett)|Leafy vegetables (average excluding salads), boiled (without addition of salt and fat)|Légumes feuille (moyenne sans salade), cuits (sans adjonction de graisse ni de sel)|Verdura a foglia (media esclusa la lattuga), cotta (senza aggiunta di grassi o sale)|41|26|3|13|94
1165|Blattgemüse (Durchschnitt exkl. Salate), gedämpft (ohne Zugabe von Salz)|Leafy vegetables (average excluding salads), steamed (without addition of salt)|Légumes feuille (moyenne sans salade), à la vapeur  (sans adjonction de sel)|Verdura a foglia (media esclusa la lattuga), al vapore (senza aggiunta di grassi o sale)|41|27|3|14|97
1166|Blattgemüse (Durchschnitt exkl. Salate), gedünstet (ohne Zugabe von Salz und Fett)|Leafy vegetables (average excluding salads), stewed (without addition of salt and fat)|Légumes feuille (moyenne sans salade), à l'étuvée (sans adjonction de graisse ni de sel)|Verdura a foglia (media esclusa la lattuga), stufata (senza aggiunta di grassi o sale)|41|28|3|14|101
1167|Kohlgemüse (Durchschnitt), roh|Cabbage vegetables (average), raw|Légumes crucifères (famille des choux) moyenne, crus|Cavoli (media), crudi|24|33|5|22|134
1168|Fischstäbchen (paniert und vorfritiert), gebraten in HOLL-Rapsöl|Fish fingers/sticks (breaded and pre deep fried), fried in HOLL rapeseed oil|Bâtonnet de poisson (pané et préfrit), grillé à l'huile de colza HOLL|Bastoncino di pesce (impanato e prefritto), cotto in olio di colza HOLL|15|168|189|160|1260
1169|Fischstäbchen (paniert und vorfritiert), im Ofen gebacken (ohne Zugabe von Fett)|Fish fingers/sticks (breaded and pre deep fried), oven baked (without addition of fat)|Bâtonnet de poisson (pané et préfrit), au four (sans adjonction de graisse)|Bastoncino di pesce (impanato e prefritto), cotto al forno (senza aggiunta di grasso)|15|176|124|167|1050
1170|Samen, Kerne, Nüsse (Durchschnitt), ungesalzen|Seeds, kernels, nuts (average), unsalted|Graines oléagineuses et fruits à coque (moyenne), non salés|Semi e noci (media), senza aggiunta di sale|22|94|529|208|2550
1171|Mineralwasser Adello|Mineral water, Adello|Eau minérale Adello|Acqua minerale Adello|7|0|0|0|0
1172|Mineralwasser Cristallo (Lostorf)|Mineral water, Cristallo (Lostorf)|Eau minérale Cristallo (Lostorf)|Acqua minerale Cristallo (Lostorf)|7|0|0|0|0
1173|Mineralwasser Knutwiler|Mineral water, Knutwiler|Eau minérale Knutwiler|Acqua minerale Knutwiler|7|0|0|0|0""",
    """1176|Kuchenteig (mit Butter), ungebacken|Cake dough (with butter), raw|Pâte à gâteau brisée (au beurre), crue|Pasta per torta (con burro), cruda|81|385|212|67|1570
1177|Hefeteig (mit pflanzlichem Fett), süss, ungebacken|Yeast dough (with vegetable fat), sweet, raw|Pâte lévée (avec graisse végétale), sucrée, crue|Pasta lievitata (con grassa vegetale), dolce, cruda|81|399|111|92|1260
1178|Mineralwasser Badoit (St Galmier)|Mineral water Badoit (St Galmier)|Eau minérale Badoit (St Galmier)|Acqua minerale Badoit (St Galmier)|7|0|0|0|0
1181|Quarkblätterteig (mit pflanzlichem Fett), ungebacken|Curd cheese puff pastry (with vegetable fat), raw|Pâte feuilletée, au séré et à la graisse végétale, crue|Pasta sfoglia di quark (con grasso vegetale), cruda|81|288|269|71|1610
1182|Quarkblätterteig (mit Butter), ungebacken|Curd cheese puff pastry (with butter), raw|Pâte feuilletée, au séré et au beurre, crue|Pasta sfoglia di quark (con burro), cruda|81|290|283|71|1670
1183|Bier Panache (Durchschnitt)|Beer shandy (average)|Bière panachée (moyenne)|Birra panaché (media)|74|71|0|2|162
1184|Latte macchiato, ungezuckert|Latte macchiato, no sugar added|Latte macchiato, non sucré|Latte macchiato, non zuccherato|90|37|32|25|226
1185|Milchkaffee dunkel, ungezuckert|Flat white (little milk), no sugar added|Café au lait (foncé), non sucré|Caffelatte (scuro), non zuccherato|90|12|9|7|67
1186|Milchkaffee hell, ungezuckert|Flat white (much milk), no sugar added|Café au lait (clair), non sucré|Caffelatte, chiaro, non zuccherato|90|16|13|10|93
1187|Milchkaffee, ungezuckert|Flat white, no sugar added|Café au lait, non sucré|Caffelatte, non zuccherato|90|14|11|9|83
1188|Café crème, ungezuckert|Coffee with coffee cream, no sugar added|Café crème, non sucré|Caffè lungo, con cremino, non zuccherato|87|5|11|3|56
1189|Ristretto crème, ungezuckert|Ristretto with coffee cream, no sugar added|Ristretto crème, non sucré|Ristretto, con cremino, non zuccherato|87|13|43|8|195
1190|Espresso crème, ungezuckert|Espresso with coffee cream, no sugar added|Expresso crème, non sucré|Espresso, con cremino, non zuccherato|87|8|25|5|117
1191|Blauschimmelkäse (Durchschnitt)|Blue cheese (average)|Fromage bleu (moyenne)|Formaggio blu (in media)|39|1|326|191|1530
1192|Joghurt, gezuckert (Durchschnitt)|Yoghurt with added sugar (average)|Yogourt sucré (moyenne)|Yogurt zuccherato (media)|10|147|34|37|443
1193|Hart- und Halbhartkäse, vollfett (Durchschnitt)|Hard and semi hard cheese, full fat (average)|Fromage à pâte dure et mi-dure, gras (moyenne)|Formaggio a pasta dura e semi dura, grasso (in media)|39|0|321|266|1640
1194|Milch (Durchschnitt)|Milk (average)|Lait (moyenne)|Latte (media)|11|48|29|32|245
1195|Rahm (Durchschnitt)|Cream (average)|Crème (en moyenne)|Panna (media)|12|33|286|22|1150
1196|Reibkäse|Cheese grated|Fromage râpé|Formaggio grattugiato|39|0|318|284|1660
1197|Weichkäse (Durchschnitt ohne fettreduzierte Varianten)|Soft cheese (average without fat reduced products)|Fromage à pâte molle (moyenne sans produits allégés en matière grasse)|Formaggio a pasta molle (media senza prodotti sgrassati)|40|0|277|194|1360
1198|Birchermüesli, zubereitet (ungezuckert)|Birchermüesli, prepared (no sugar added)|Birchermüesli, préparé (non sucré)|Birchermüesli, preparato (non zuccherato)|92|111|31|26|361
1199|Essig-Öl-Salatsauce, hausgemacht (mit Rapsöl)|Vinegar-oil-salad dressing, home-made (with rapeseed oil)|Sauce à salade "huile-vinaigre", faite maison (avec huile de colza)|Salsa per insalata "aceto-olio", fatta in casa (con olio di colza)|93|25|302|7|1180
1200|Salatsauce italienisch, hausgemacht (mit Olivenöl)|Salad dressing italian style, home-made (with olive oil)|Sauce à salade italienne, faite maison (avec huile d'olive)|Salsa per insalata italiana, fatta in casa (con olio d'oliva)|93|10|461|3|1730
1201|Salatsauce französisch, hausgemacht (mit Rapsöl)|Salad dressing french style, home-made (with rapeseed oil)|Sauce à salade française, faite maison (avec huile de colza)|Salsa per insalata francese, fatta in casa (con olio di colza)|93|13|408|9|1550
1202|Vinaigrette (mit Rapsöl)|Vinaigrette dressing (with rapeseed oil)|Vinaigrette (avec huile de colza)|Vinaigrette (con olio di colza)|93|18|229|42|955
1211|Berner Alpkäse|Bernese alp cheese|Fromage des alpes bernoises|Formaggio delle alpi di Berna|39|0|383|271|1880
1212|Berner Hobelkäse|Bernese cheese for slicing|Berner Hobelkäse (fromage à rebibes)|Berner Hobelkäse (rotoli di formaggio)|39|0|412|300|2030
1248|Basler Leckerli|Basler Leckerli (Swiss biscuit from Basel)|Leckerli de Bâle|Leckerli di Basilea|77|750|79|75|1740
1253|Amaro Ramazzotti (30 vol%)|Amaro Ramazzotti (30 vol%)|Amaro Ramazzotti (30 vol%)|Amaro Ramazzotti (30 vol%)|45|179|0|0|953
1262|Malibu Coconut (21 vol%)|Malibu Coconut (21 vol%)|Malibu Coconut (21 vol%)|Malibu Coconut (21 vol%)|45|193|0|0|786
1263|Pastis 51 de Marseille (45 vol%)|Pastis 51 de Marseille (45 vol%)|Pastis 51 de Marseille (45 vol%)|Pastis 51 de Marseille (45 vol%)|45|21|0|0|1130
1265|Suze (20 vol%)|Suze (20 vol%)|Suze (20 vol%)|Suze (20 vol%)|45|154|0|0|702
1267|Wurzel- und Knollengemüse (Durchschnitt), roh|Root and tuber vegetables (average), raw|Légumes racines et tubercules (moyenne), crus|Verdura, tuberi e radici (media), cruda|24|72|4|9|175
1268|Bauernbrot|Farmers' bread|Pain paysan|Pane contadino|75|443|20|92|1020
1269|Fermentierter Teig|Fermented dough|Pâte fermentée|Impasto fermentato|81|383|9|78|841
1272|Grittibänz|Grittibänz (Swiss bread man)|Bonhomme de pâte|Grittibänz (pane dolce)|18|469|111|92|1380
1273|Weisswurst|Weisswurst (veal sausage)|Saucisse blanche|Salsiccia bianca di carne di vitello (Weisswurst)|66|6|189|118|910
1399|Knöpflimehl|Spätzle flour|Farine à spätzli|Farina per knöpfli|19|676|15|129|1470
1460|Butterzopf, Vollkorn|Braided bread, wholemeal, made with butter|Tresse au beurre, au blé entier|Treccia al burro, integrale|75|404|64|95|1150
1463|Semmeli|Semmeli (bread roll, white)|Petit pain "ballon"|Panino "michetta"|75|485|9|92|1040""",
    """1475|Fondue moitié-moitié, zubereitet|Fondue moitié-moitié, prepared|Fondue moitié-moitié, préparée|Fondue moitié-moitié, preparato|67|10|208|168|1210
1476|Fondue mit Apfelwein, zubereitet|Fondue, prepared with cider|Fondue, préparée avec du cidre|Fondue, preparato con sidro di mele|67|16|214|187|1170
1478|Älplermagronen, zubereitet|Macaroni from the alps, prepared|Macaronis de l'alpage, préparés|Maccheroni dell'alpigiano, preparati|67|178|90|60|752
1479|Apfelwähe/-kuchen, hausgemacht, gebacken (mit Blätterteig)|Apple pie, homemade, baked (with puff pastry)|Tarte aux pommes, faite maison, cuite au four (pâte feuilletée)|Torta di mele, fatta in casa, cotta nel forno (pasta sfoglia)|94|197|75|27|669
1480|Apfelwähe/-kuchen, hausgemacht, gebacken (mit Kuchenteig)|Apple pie, homemade, baked (with cake dough)|Tarte aux pommes, faite maison, cuite au four (pâte brisée)|Torta di mele, fatta in casa, cotta nel forno (pasta per torta)|94|205|73|29|679
1481|Aprikosenwähe/-kuchen, hausgemacht, gebacken (mit Blätterteig)|Apricot pie, homemade, baked (with puff pastry)|Tarte aux abricots, faite maison, cuite au four (pâte feuilletée)|Torta d'albicocca, fatta in casa, cotta nel forno (pasta sfoglia)|94|178|74|31|642
1482|Aprikosenwähe/-kuchen, hausgemacht, gebacken (mit Kuchenteig)|Apricot pie, homemade, baked (with cake dough)|Tarte aux abricots, faite maison, cuite au four (pâte brisée)|Torta di albicocca, fatta in casa, cotta nel forno (pasta per torta)|94|186|72|33|653
1483|Birnenwähe/-kuchen, hausgemacht, gebacken (mit Blätterteig)|Pear pie, homemade, baked (with puff pastry)|Tarte aux poires, faite maison, cuite au four (pâte feuilletée)|Torta di pera, fatta in casa, cotta nel forno (pasta sfoglia)|94|192|75|28|673
1484|Birnenwähe/-kuchen, hausgemacht, gebacken (mit Kuchenteig)|Pear pie, homemade, baked (with cake dough)|Tarte aux poires, faite maison, cuite au four (pâte brisée)|Torta di pera, fatta in casa, cotta nel forno (pasta per torta)|94|199|73|31|683
1485|Brombeerwähe/-kuchen, hausgemacht (mit süssem Mürbeteig)|Blackberry pie, homemade (with sweet short pastry base)|Tarte aux mûres, faite maison (avec pâte brisée sucrée)|Torta di mora, fatta in casa (con pasta frolla dolce)|94|223|117|32|896
1487|Crêpes nature, zubereitet|Thin pancakes, prepared|Crêpe fine nature, préparée|Crêpes al naturale, preparati|67|189|131|94|969
1488|Crêpes mit Zimt und Zucker, zubereitet|Thin pancakes with sugar and cinnamon, prepared|Crêpe fine au sucre et cannelle, préparée|Crêpes al zucchero con cannella, preparati|95|288|114|82|1060
1489|Crêpes mit Camembert, zubereitet|Thin pancakes with camembert cheese, prepared|Crêpe fine au camembert, préparée|Crêpes al formaggio Camembert, preparati|67|147|154|119|1030
1491|Crêpes mit Champignonfüllung, zubereitet|Thin pancakes with mushrooms, prepared|Crêpe fine aux champignons, préparée|Crêpes ai funghi prataiolo, preparati|67|78|89|58|575
1493|Crêpes mit Gemüsefüllung, zubereitet|Thin pancakes with vegetable filling, prepared|Crêpe fine aux légumes, préparée|Crêpes alla verdura, preparati|67|138|91|60|687
1494|Crêpes mit Nutella, zubereitet|Thin pancakes with Nutella, prepared|Crêpe fine à la Nutella, préparée|Crêpes alla Nutella, preparati|95|357|221|78|1570
1495|Crêpes mit Schinken, zubereitet|Thin pancakes with ham, prepared|Crêpe fine au jambon, préparée|Crêpes al prosciutto, preparati|67|131|96|128|801
1496|Crêpes mit Speck, zubereitet|Thin pancakes with bacon, prepared|Crêpe fine au lard, préparée|Crêpes al lardo, preparati|67|149|162|112|1050
1498|Crevettencocktail, zubereitet|Shrimp cocktail, prepared|Cocktail de crevettes, préparé|Cocktail di gamberi, preparato|96|40|134|44|697
1500|Eieromeletten, zubereitet|French omelette, prepared|Omelette à la française, préparée|Omelette francese, preparato|67|14|111|114|627
1501|Eieromeletten mit Schinken, zubereitet|French omelette with ham, prepared|Omelette à la française au jambon, préparée|Omelette francese al prosciutto, preparato|67|13|96|128|596
1502|Eieromeletten mit Käse, zubereitet|French omelette with cheese, prepared|Omelette à la française au fromage, préparée|Omelette francese al formaggio, preparato|67|12|145|140|796
1503|Eieromeletten mit Speck, zubereitet|French omelette with bacon, prepared|Omelette à la française au lard, préparée|Omelette francese al lardo, preparato|67|13|134|125|729
1504|Flammkuchen, gebacken|French pizza from Alsace, baked|Tarte flambée, cuite au four|Flammkuchen, cotto nel forno|97|270|134|78|1100
1505|Sandwich (Baguette) mit Fleischkäse|Sandwich (baguette bread) with luncheon meat|Sandwich (baguette) au fromage d'Italie|Sandwich (baguette) con Fleischkäse (pasticcio di carne)|98|253|90|80|910
1506|Sandwich (Ruchbrot) mit Fleischkäse|Sandwich (brown bread) with luncheon meat|Sandwich (pain bis) au fromage d'Italie|Sandwich (pane bigio) con Fleischkäse (pasticcio di carne)|98|220|91|82|868
1507|Griessschnitte, zubereitet (mit teilentrahmter Milch)|Semolina slice, prepared (with partially skimmed milk)|Tranche de semoule, préparée (avec du lait partiellement écrémé)|Fetta di semolino, preparato (con latte parzialmente scremato)|67|147|58|63|582
1508|Griessschnitte, zubereitet (mit Vollmilch)|Semolina slice, prepared (with full fat milk)|Tranche de semoule, préparée (avec du lait entier)|Fetta di semolino, preparato (con latte intero)|67|148|75|63|646
1509|Griessbrei, zubereitet (mit teilentrahmter Milch, ohne Zugabe von Zucker)|Semolina pudding, prepared (with partially skimmed milk, without addition of sugar)|Semoule, préparée (avec du lait partiellement écrémé, sans adjonction de sucre)|Semolino, preparato (con latte parzialmente scremato, senza aggiunta di zucchero)|92|116|24|47|370
1510|Griessbrei, zubereitet (mit Vollmilch, ohne Zugabe von Zucker)|Semolina pudding, prepared (with full fat milk, without addition of sugar)|Semoule, préparée (avec du lait entier, sans adjonction de sucre)|Semolino, preparato (con latte intero, senza aggiunta di zucchero)|92|115|31|48|394""",
    """1511|Haferbrei, zubereitet (mit Vollmilch, ohne Zugabe von Zucker)|Porridge, prepared (with full fat milk, without addition of sugar)|Porridge, préparé (avec du lait entier, sans adjonction de sucre)|Pappa d'avena, preparata (con latte intero, senza aggiunta di zucchero)|92|161|63|63|627
1512|Haferbrei, zubereitet (mit teilentrahmter Milch, ohne Zugabe von Zucker)|Porridge, prepared (with partially skimmed milk, without addition of sugar)|Porridge, préparé (avec du lait partiellement écrémé, sans adjonction de sucre)|Pappa d'avena, preparata (con latte parzialmente scremato, senza aggiunta di zucchero)|92|161|47|64|571
1513|Milchreis, zubereitet (mit teilentrahmter Milch, ohne Zugabe von Zucker)|Rice pudding, prepared (with partially skimmed milk, without addition of sugar)|Riz au lait, préparé (avec du lait partiellement écrémé, sans adjonction de sucre)|Riso al latte, preparato (con latte parzialmente scremato, senza aggiunta di zucchero)|92|194|28|53|524
1514|Milchreis, zubereitet (mit Vollmilch, ohne Zugabe von Zucker)|Rice pudding, prepared (with full fat milk, without addition of sugar)|Riz au lait, préparé (avec du lait entier, sans adjonction de sucre)|Riso al latte, preparato (con latte intero, senza aggiunta di zucchero)|92|193|51|52|608
1515|Fotzelschnitte ungezuckert|French toast unsweetened|Pain perdu non sucré|Fotzelschnitte non zuccherato|95|243|99|80|925
1516|Kartoffelsalat mit Mayonnaise-Joghurt-Sauce|Potato salad with mayonnaise yogurt dressing|Salade de pommes de terre (sauce mayonnaise et yogourt)|Insalata di patate (salsa di maionese e yogurt)|96|123|21|18|330
1517|Kartoffelsalat mit Essig-Öl-Sauce|Potato salad with oil and vinagre dressing|Salade de pommes de terre, sauce au vinaigre et huile|Insalata di patate con salsa aceto-olio|96|127|38|17|399
1518|Kartoffelstock, zubereitet (mit halbentrahmter Milch und Butter)|Mashed potatoes, prepared (with half skimmed milk and butter)|Purée de pommes de terre, préparée (avec du lait demi-écrémeé et du beurre)|Purea di patate, preparata (con latte semiscremato e burro)|73|129|30|22|380
1519|Kartoffelstock, zubereitet (mit Rahm und Butter)|Mashed potatoes, prepared (with cream and butter)|Purée de pommes de terre, préparée (avec de la crème et du beurre)|Purea di patate, preparata (con panna e burro)|73|129|84|20|576
1520|Sandwich (Ruchbrot) mit Weichkäse|Sandwich (brown bread) with soft cheese|Sandwich (pain bis) au fromage à pâte molle|Sandwich (pane bigio) al formaggio a pasta molle|98|188|74|65|722
1521|Sandwich (Baguette) mit Weichkäse|Sandwich (baguette bread) with soft cheese|Sandwich (baguette) au fromage à pâte molle|Sandwich (baguette) con formaggio a pasta molle|98|215|73|63|757
1522|Mehlomeletten, hausgemacht, zubereitet|Flour omelette, homemade, prepared|Crêpe nature, préparée|Omelette tipo "crêpes", preparato|67|220|63|69|731
1523|Mehlomeletten mit Käse, zubereitet|Flour omelette with cheese, prepared|Crêpe au fromage, préparée|Omelette tipo "crêpes" al formaggio, preparato|67|182|88|99|811
1524|Mehlomeletten mit Champignonfüllung, zubereitet|Flour omelette filled with mushrooms, prepared|Crêpe aux champignons, préparée|Omelette tipo "crêpes" ai funghi prataiolo, preparato|67|116|65|54|540
1525|Mehlomeletten mit Gemüsefüllung, zubereitet|Flour omelette filled with vegetables, prepared|Crêpe aux légumes, préparée|Omelette tipo "crêpes" alle verdure, preparato|67|176|55|53|603
1526|Mehlomeletten mit Schinken, zubereitet|Flour omelette with ham, prepared|Crêpe au jambon, préparée|Omelette tipo "crêpes" al prosciutto, preparato|67|172|51|97|651
1527|Mehlomeletten mit Speck, zubereitet|Flour omelette with bacon, prepared|Crêpe au lard, préparée|Omelette tipo "crêpes" al lardo, preparato|67|172|89|93|784
1528|Pflaumenwähe/-kuchen, hausgemacht, gebacken (mit Blätterteig)|Plum pie, homemade, baked (with puff pastry)|Tarte aux prunes, faite maison, cuite au four (pâte feuilletée)|Torta di prugna, fatta in casa, cotta nel forno (pasta sfoglia)|94|186|75|29|655
1529|Zwetschgenwähe/-kuchen, hausgemacht, gebacken (mit Blätterteig)|Prune plum pie, homemade, baked (with puff pastry)|Tarte aux pruneaux, faite maison, cuite au four (pâte feuilletée)|Torta di prugna susina, fatta in casa, cotta nel forno (pasta sfoglia)|94|176|74|29|640
1530|Pflaumenwähe/-kuchen, hausgemacht, gebacken (mit Kuchenteig)|Plum pie, homemade, baked (with cake dough)|Tarte aux prunes, faite maison, cuite au four (pâte brisée)|Torta di prugna, fatta in casa, cotta nel forno (pasta per torta)|94|194|73|32|665
1531|Zwetschgenwähe/-kuchen, hausgemacht, gebacken (mit Kuchenteig)|Prune plum pie, homemade, baked (with cake dough)|Tarte aux pruneaux, faite maison, cuite au four (pâte brisée)|Torta di prugna susina, fatta in casa, cotta nel forno (pasta per torta)|94|184|72|32|650
1532|Pizza al tonno, gebacken|Pizza with tuna, baked|Pizza au thon, cuite au four|Pizza al tonno, cotta nel forno|99|266|75|119|946
1533|Pizza Calzone, gebacken|Pizza Calzone, baked|Pizza Calzone, cuite au four|Pizza Calzone, cotta nel forno|99|267|77|115|946
1534|Pizza Hawaii, gebacken|Pizza Hawaii, baked|Pizza Hawaii, cuite au four|Pizza Hawaii, cotta nel forno|99|243|64|95|824
1535|Pizza Margherita, gebacken|Pizza Margherita, baked|Pizza Margherite, cuite au four|Pizza Margherita, cotta nel forno|99|300|84|99|1000
1536|Pizza mit Mascarpone und Rucola, gebacken|Pizza with mascarpone and rocket, baked|Pizza au mascarpone et roquette, cuite au four|Pizza con mascarpone e rucola, cotta nel forno|99|276|97|95|1000
1537|Pizza Prosciutto e Funghi, gebacken|Pizza with ham and mushrooms, baked|Pizza au jambon et champignon, cuite au four|Pizza Prosciutto e Funghi, cotta nel forno|99|240|70|108|862
1538|Pizza Prosciutto, gebacken|Pizza with ham, baked|Pizza au jambon, cuite au four|Pizza Prosciutto, cotta nel forno|99|288|65|107|924""",
    """1539|Pizza Quattro Formaggi, gebacken|Pizza with four cheeses, baked|Pizza aux quatre fromages, cuite au four|Pizza Quattro Formaggi, cotta nel forno|99|372|106|123|1250
1540|Pizza mit Gemüse, gebacken|Pizza with vegetables, baked|Pizza aux légumes, cuite au four|Pizza alle verdure, cotta nel forno|99|176|32|57|527
1541|Quiche Lorraine, gebacken (mit Kuchenteig)|Quiche Lorraine, baked (with cake dough)|Quiche Lorraine, cuite au four (pâte brisée)|Quiche Lorraine, cotta nel forno (pasta per torta)|97|145|236|91|1280
1542|Quiche Lorraine, gebacken (mit Blätterteig)|Quiche Lorraine, baked (with puff pastry)|Quiche Lorraine, cuite au four (pâte feuilletée)|Quiche Lorraine, cotta nel forno (pasta sfoglia)|97|115|248|85|1260
1543|Käsekuchen, gebacken (mit Kuchenteig)|Savoury cheese quiche, baked (with cake dough)|Gateau au fromage, cuit au four (pâte brisée)|Torta al formaggio, cotta nel forno (pasta per torta)|97|145|207|142|1260
1544|Käsekuchen, gebacken (mit Blätterteig)|Savoury cheese quiche, baked (with puff pastry)|Gateau au fromage, cuit au four (pâte feuilletée)|Torta al formaggio, cotta nel forno (pasta sfoglia)|97|116|218|137|1240
1545|Kirschenwähe/-kuchen, hausgemacht, gebacken (mit Blätterteig)|Cherry pie, homemade, baked (with puff pastry)|Tarte aux cerises, faite maison, cuite au four (pâte feuilletée)|Torta di ciliegie, fatta in casa, cotta nel forno (pasta sfoglia)|94|207|76|31|699
1546|Kirschenwähe/-kuchen, hausgemacht, gebacken (mit Kuchenteig)|Cherry pie, homemade, baked (with cake dough)|Tarte aux cerises, faite maison, cuite au four (pâte brisée)|Torta di ciliegie, fatta in casa, cotta nel forno (pasta per torta)|94|215|74|33|709
1547|Rhabarberwähe/-kuchen, hausgemacht, gebacken (mit Blätterteig)|Rhubarb pie, homemade, baked (with puff pastry)|Tarte à la rhubarbe, faite maison, cuite au four (pâte feuilletée)|Torta di rabarbaro, fatta in casa, cotta nel forno (pasta soglia)|94|123|75|30|556
1548|Rhabarberwähe/-kuchen, hausgemacht, gebacken (mit Kuchenteig)|Rhubarb pie, homemade, baked (with cake dough)|Tarte à la rhubarbe, faite maison, cuite au four (pâte brisée)|Torta di rabarbaro, fatta in casa, cotta nel forno (pasta per torta)|94|130|73|33|566
1549|Sandwich (Baguette) mit Rohschinken|Sandwich (baguette bread) with raw ham|Sandwich (baguette) au jambon cru|Sandwich (baguette) al prosciutto crudo|98|188|54|88|683
1550|Sandwich (Ruchbrot) mit Rohschinken|Sandwich (brown bread) with raw ham|Sandwich (pain bis) au jambon cru|Sandwich (pane bigio) al prosciutto crudo|98|164|55|90|652
1551|Sandwich (Baguette) mit Aufschnitt|Sandwich (baguette bread) with cold cuts|Sandwich (baguette) à la charcuterie|Sandwich (baguette) con affettati|98|173|68|53|647
1552|Sandwich (Ruchbrot) mit Aufschnitt|Sandwich (brown bread) with cold cuts|Sandwich (pain bis) à la charcuterie|Sandwich (pane bigio) con affettati|98|153|68|55|620
1553|Sandwich (Baguette) mit Trockenfleisch|Sandwich (baguette bread) with dried meat|Sandwich (baguette) à la viande séchée|Sandwich (baguette) con carne secca|98|184|37|72|585
1554|Sandwich (Ruchbrot) mit Trockenfleisch|Sandwich (brown bread) with dried meat|Sandwich (pain bis) à la viande séchée|Sandwich (pane bigio) con carne secca|98|162|38|74|557
1555|Sandwich (Baguette) mit Salami|Sandwich (baguette bread) with salami|Sandwich (baguette) au salami|Sandwich (baguette) con salame|98|184|62|58|655
1556|Sandwich (Ruchbrot) mit Salami|Sandwich (brown bread) with salami|Sandwich (pain bis) au salami|Sandwich (pane bigio) con salame|98|162|63|59|626
1557|Sandwich (Baguette) mit Schinken|Sandwich (baguette bread) with ham|Sandwich (baguette) au jambon|Sandwich (baguette) al prosciutto|98|174|35|63|544
1558|Sandwich (Ruchbrot) mit Schinken|Sandwich (brown bread) with ham|Sandwich (pain bis) au jambon|Sandwich (pane bigio) al prosciutto|98|153|36|64|517
1559|Sandwich (Baguette) mit Halbhartkäse|Sandwich (baguette bread) with semi hard cheese|Sandwich (baguette) au fromage à pâte mi-dure|Sandwich (Baguette) al formaggio a pasta semi dura|98|202|73|67|740
1560|Sandwich (Ruchbrot) mit Halbhartkäse|Sandwich (brown bread) with semi hard cheese|Sandwich (pain bis) au fromage à pâte mi-dure|Sandwich (pane bigio) al formaggio a pasta semi dura|98|176|74|69|707
1561|Sandwich (Baguette) mit Mozzarella|Sandwich (baguette bread) with mozzarella|Sandwich (baguette) à la mozzarella|Sandwich (baguette) con mozzarella|98|202|59|59|676
1562|Sandwich (Ruchbrot) mit Mozzarella|Sandwich (brown bread) with mozzarella|Sandwich (pain bis) à la mozzarella|Sandwich (pane bigio) con mozzarella|98|177|60|61|644
1566|Spinatkuchen, gebacken (mit Kuchenteig)|Spinach quiche, baked (with cake dough)|Gateau aux épinards, cuit au four (pâte brisée)|Torta ai spinaci, cotta nel forno (pasta per torta)|97|138|119|64|799
1567|Spinatkuchen, gebacken (mit Blätterteig)|Spinach quiche, baked (with puff pastry)|Gateau aux épinards, cuit au four (pâte feuilletée)|Torta ai spinaci, cotta nel forno (pasta sfoglia)|97|114|128|60|786
1568|Wurstsalat, zubereitet|Sausage salad, prepared|Salade de cervelas, préparée|Insalata di cervelat, preparata|96|13|211|71|926
1569|Wurst-Käse-Salat, zubereitet|Cheese and sausage salad, prepared|Salade de cervelas et fromage, préparée|Insalata di cervelat e formaggio, preparata|96|7|226|138|1080
1572|Kebab im Fladenbrot|Kebab in pita bread|Kebab (dürüm)|Kebab in piadina|98|146|34|76|509
1573|Coleslaw Salat, zubereitet|Coleslaw salad, prepared|Salade Coleslaw, préparée|Insalata Coleslaw, preparata|96|47|98|16|491
1577|Bami Goreng, zubereitet|Bami Goreng, prepared|Bami Goreng, préparé|Bami Goreng, preparato|100|131|24|135|547
1579|Nasi Goreng, zubereitet|Nasi Goreng, prepared|Nasi Goreng, préparé|Nasi Goreng, preparato|100|161|18|108|528
1580|Gemüsegratin, gebacken|Vegetable au gratin, baked|Gratin de légumes|Gratin di verdura|97|24|39|26|242""",
    """1582|Hackbraten, hausgemacht, im Ofen gebacken|Meat loaf, homemade, baked in the oven|Rôti de viande hachée, fait maison, cuit au four|Polpettone, fatto in casa, cotto al forno|67|81|90|150|732
1583|Hackplätzli (Rind), hausgemacht, gebraten in Rapsöl HOLL|Burger patty (beef), homemade, pan fried in HOLL rapeseed oil|Hamburger (boeuf), fait maison, grillé à l'huile de colza HOLL|Hamburger (manzo), fatto in casa, cotto in olio di colza HOLL|2|64|147|178|962
1584|Risotto ohne Käse, zubereitet|Risotto without cheese, prepared|Risotto sans fromage, cuit|Risotto senza formaggio, cotto|31|249|16|24|528
1585|Pilzrisotto, zubereitet|Mushroom risotto, prepared|Risotto aux champignons, cuit|Risotto ai funghi, cotto|67|185|39|42|543
1586|Hirsotto, gekocht|Millet risotto, cooked|Potée au millet, cuite|Migliotto, cotto|32|248|32|38|617
1587|Gerstotto, gekocht|Barley risotto, cooked|Potée à l'orge, cuite|Orzotto, cotto|32|223|24|32|562
1588|Weizenotto, gekocht|Wheat risotto, cooked|Potée au blé, cuite|Granotto, cotto|67|275|31|53|722
1589|Wienerli, gekocht|Wienerli (Swiss sausage), cooked|Saucisse de Vienne, cuite|Salsiccia viennese, cotta|66|6|184|130|911
1590|Hot Dog in Weissbrot mit Ketchup und Senf|Hot Dog in white bread with ketchup and mustard|Hot Dog avec pain blanc, ketchup et moutarde|Hot Dog in pane bianco con ketchup e senape|67|296|63|91|908
1592|Johannisbeerwähe/-kuchen, hausgemacht (mit süssem Mürbeteig)|Red currant pie, homemade (with sweet short pastry base)|Tarte aux groseilles rouges, faite maison (avec pâte brisée sucrée)|Torta di ribes, fatta in casa (avec pasta frolla dolce)|94|226|117|35|902
1593|Johannisbeerwähe/-kuchen, hausgmacht, gebacken (mit Blätterteig)|Red currant pie, homemade, baked (with puff pastry)|Tarte aux groseilles rouges, faite maison, cuite au four (pâtes feuilletée)|Torta di ribes, fatta in casa, cotta nel forno (pasta sfoglia)|94|164|78|36|661
1594|Brombeerwähe/-kuchen, hausgemacht, gebacken (mit Blätterteig)|Blackberry pie, homemade, baked (with puff pastry)|Tarte aux mûres, faite maison, cuite au four (pâte feuilletée)|Torta di mora, fatta in casa, cotta nel forno (pasta sfoglia)|94|160|78|33|651
1595|Johannisbeerwähe/-kuchen, hausgemacht, gebacken (mit Kuchenteig)|Red currant pie, homemade, baked (with cake dough)|Tarte aux groseilles rouges, faite maison, cuite au four (pâte brisée)|Torta di ribes, fatta in casa, cotta nel forno (pasta per torta)|94|171|76|39|670
1596|Brombeerwähe/-kuchen, hausgemacht, gebacken (mit Kuchenteig)|Blackberry pie, homemade, baked (with cake dough)|Tarte aux mûres, faite maison, cuite au four (pâte brisée)|Torta di mora, fatta in casa, cotta nel forno (pasta per torta)|94|167|76|35|662
1597|Teigwarensalat mit italienischer Sauce|Pasta salat with Italian dressing|Salade de pâtes à la sauce italienne|Insalata di pasta con salsa italiana|96|126|60|55|543
1598|Teigwarensalat mit französischer Sauce|Pasta salad with French dressing|Salade de pâtes à la sauce française|Insalata di pasta con salsa francese|96|126|56|56|527
1599|Kartoffelgratin dauphinois, zubereitet|Potatoes au gratin "dauphinois", prepared|Gratin de pommes de terre dauphinois, préparé|Patate al gratin "dauphinois", preparate|97|112|78|25|530
1600|Kartoffelgratin Savoyer Art, zubereitet|Potatoes au gratin "savoyard", prepared|Gratin de pommes de terre savoyard, préparé|Patate al gratin "savoyard", preparate|97|105|26|23|326
1601|Käseschnitte, zubereitet|Cheese bread slices, prepared|Croûte au fromage, préparée|Crostone al formaggio, preparato|67|259|120|136|1130
1602|Rührei, zubereitet|Scrambled eggs, prepared|Oeufs brouillés, préparés|Uovo strapazzato, preparato|67|14|108|111|611
1603|Rührei mit Kräutern, zubereitet|Scrambled egg with herbs, prepared|Oeufs brouillés aux herbes, préparés|Uovo strapazato alle erbe, preparato|67|19|100|106|584
1604|Rührei mit Champignons, zubereitet|Scrambled eggs with mushrooms, prepared|Oeufs brouillés aux champignons, préparés|Uovo strapazzato ai funghi champignon, preparato|67|15|90|98|528
1605|Rührei mit Käse, zubereitet|Scrambled eggs with cheese, prepared|Oeufs brouillés au fromage, préparés|Uovo strapazzato al formaggio, preparato|67|13|115|117|648
1606|Rührei mit Schinken, zubereitet|Scrambled eggs with ham, prepared|Oeufs brouillés au jambon, préparés|Uovo strapazzato al prosciutto, preparato|67|13|96|128|595
1607|Russischer Salat, zubereitet|Russian salad, prepared|Salade russe, préparée|Insalata russa, preparata|96|97|162|25|824
1609|Taboulé, zubereitet (mit Bulgur)|Taboulé, prepared (with Bulgur)|Taboulé, préparé (avec Boulgour)|Taboulé, preparato (con Bulgur)|96|115|55|23|460
1610|Taboulé, zubereitet (mit Couscous)|Taboulé, prepared (with Couscous)|Taboulé, préparé (avec Couscous)|Taboulé, preparato (con Couscous)|96|150|62|31|552
1611|Teigwarenauflauf mit Schinken, zubereitet|Pasta gratin with ham, prepared|Gratin de pâtes au jambon, préparé|Pasta al forno con prosciutto, preparato|97|144|70|102|684
1612|Joghurt-Salatsauce (ohne Öl)|Yogurt dressing (without oil)|Sauce à salade au yogourt (sans huile)|Salsa per insalate con yogurt (senza olio)|93|45|30|32|243
1613|Thonsalat an Essig-Öl-Sauce (aus Thon im Wasser)|Tuna salad on oil-vinagre-dressing (made from tuna in water)|Salade de thon au naturel, sauce au vinaigre et huile|Insalata al tonno (di tonno in salamoia) con salsa aceto-olio|96|68|48|88|451
1615|Zwiebelkuchen, gebacken (mit Blätterteig)|Onion quiche, baked (with puff pastry)|Gateau aux oignons, cuit au four (pâte feuilletée)|Torta alle cipolle, cotta nel forno (pasta sfoglia)|97|139|120|48|775
1616|Zwiebelkuchen, gebacken (mit Kuchenteig)|Onion quiche, baked (with cake dough)|Gateau aux oignons, cuit au four (pâte brisée)|Torta alle cipolle, cotta nel forno (pasta per torta)|97|161|112|52|788
1617|Tomatenkuchen, gebacken (mit Blätterteig)|Tomato quiche, baked (with puff pastry)|Gateau aux tomates, cuit au four (pâte feuilletée)|Torta ai pomodori, cotta nel forno (pasta sfoglia)|97|110|121|39|712""",
    """1618|Tomatenkuchen, gebacken (mit Kuchenteig)|Tomato quiche, baked (with cake dough)|Gateu aux tomates, cuit au four (pâte brisée)|Torta ai pomodori, cotta nel forno (pasta per torta)|97|135|112|43|726
1619|Maisgriess, gekocht|Corn semolina, cooked|Semoule de maïs, cuite|Semolino di mais, cotta|34|167|2|20|336
1644|Cannelloni mit Fleischfüllung, zubereitet|Cannelloni filled with meat, prepared|Cannellonis à la viande, préparés|Cannelloni con carne, preparati|99|143|101|98|798
1646|Cannelloni mit Spinat-Ricotta-Füllung, zubereitet|Cannelloni filled with spinach and ricotta, prepared|Cannellonis aux épinards et à la ricotta, préparés|Cannelloni con ricotta e spinaci, preparati|99|146|143|78|920
1648|Chili con carne, zubereitet|Chili con carne, prepared|Chili con carne, préparé|Chili con carne, preparato|56|92|35|102|493
1649|Cordon bleu aus Kalbsplätzli, gebraten|Cordon bleu from veal schnitzel, fried|Cordon bleu de veau, sauté|Cordon bleu di vitello, preparato|0|103|111|229|978
1650|Cordon bleu aus Schweinsplätzli, gebraten|Cordon bleu from pork schnitzel, fried|Cordon bleu de porc, sauté|Cordon bleu di maiale, preparato|3|103|118|232|1010
1653|Aubergine, gedämpft (ohne Zugabe von Salz)|Eggplant, steamed (without addition of salt)|Aubergine, à la vapeur (sans adjonction de sel)|Melanzana, al vapore (senza aggiunta di sale)|41|24|1|11|88
1654|Zucchetti, gedämpft (ohne Zugabe von Salz)|Zucchini, steamed (without addition of salt)|Courgette, à la vapeur (sans adjonction de sel)|Zucchina, al vapore (senza aggiunta di sale)|41|19|3|13|75
1655|Selleriescheiben, paniert, zubereitet|Celeriac slices, breaded, prepared|Tranches de céléri, panées, préparées|Fette di sedano rapa, impanate, preparate|41|154|57|47|583
1656|Kürbisscheiben, paniert, zubereitet|Squash slices, breaded, prepared|Tranches de courge, panées, préparées|Fette di zucca, impanate, preparate|67|167|58|47|602
1657|Zucchettischeiben, paniert, zubereitet|Zucchini slices, breaded, prepared|Tranches de courgette, panées, préparées|Fette di zucchina, impanate, preparate|67|133|56|45|522
1658|Auberginenscheiben, paniert, zubereitet|Eggplant slices, breaded, prepared|Tranches d'aubergine, panées, préparées|Fette di melanzana, impanate, preparate|67|146|58|47|567
1659|Auberginen-Piccata, zubereitet|Eggplant piccata, prepared|Piccata d'aubergine, préparée|Piccata di melanzane, preparata|67|89|83|56|575
1660|Sellerie-Piccata, zubereitet|Celeriac piccata, prepared|Piccata de céleri, préparée|Piccata di sedano rapa, preparata|67|84|82|54|567
1661|Zucchetti-Piccata, zubereitet|Zucchini piccata, prepared|Piccata de courgette, préparée|Piccata di zucchina, preparata|67|65|81|52|506
1662|Kürbis-Piccata, zubereitet|Pumpkin piccata, prepared|Piccata de courge, préparée|Piccata di zucca, preparata|67|94|85|55|585
1664|Fleischlasagne, zubereitet|Meat lasagne, prepared|Lasagne de viande, préparée|Lasagne di carne, preparata|99|128|70|92|646
1665|Ratatouille, zubereitet|Ratatouille, prepared|Ratatouille, préparée|Ratatouille, preparato|41|44|22|14|195
1666|Gemüselasagne, zubereitet|Vegetable lasagne, prepared|Lasagne aux légumes, préparée|Lasagne di verdura, preparata|99|113|76|44|557
1667|Kalbspiccata, zubereitet|Veal piccata, prepared|Piccata de veau, préparée|Piccata di vitello, preparata|67|55|116|225|909
1668|Schweinspiccata, zubereitet|Porc piccata, prepared|Piccata de porc, préparée|Piccata di maiale, preparata|67|55|124|229|944
1669|Kalbsragout mit Sauce, zubereitet|Veal ragout with gravy, prepared|Ragoût de veau avec sauce, préparé|Ragù di vitello con salsa, preparato|67|31|35|113|381
1670|Pferderagout mit Sauce, zubereitet|Horse ragout with sauce, prepared|Ragoût de cheval avec sauce, préparé|Ragù di cavallo con salsa, preparato|67|31|39|124|414
1671|Schweinsragout mit Sauce, zubereitet|Pork ragout with sauce, prepared|Ragoût de porc avec sauce, préparé|Ragù di maiale con salsa, preparato|67|31|55|121|468
1672|Rindsragout mit Sauce, zubereitet|Beef ragout with sauce, prepared|Ragoût de boeuf avec sauce, préparé|Ragù di manzo con salsa, preparato|67|31|30|123|379
1673|Lammragout mit Sauce, zubereitet|Lamb ragout with sauce, prepared|Ragoût d'agneau avec sauce, préparé|Ragù d'agnello con salsa, preparato|67|31|70|114|511
1674|Pouletgeschnetzeltes an Currysauce, hausgemacht|Chicken chopped with curry sauce, homemade|Emincé de poulet à la sauce curry, fait maison|Spezzatino di pollo con salsa al curry, fatto in casa|6|33|51|158|516
1675|Riz Casimir mit Poulet, zubereitet|Riz Casimir with chicken, prepared|Riz Casimir au poulet, préparé|Riz Casimir con pollo, preparato|67|161|33|74|531
1676|Kalbsgeschnetzeltes an Currysauce, hausgemacht|Veal chopped with curry sauce, homemade|Emincé de veau à la sauce curry, fait maison|Spezzatino di vitello con salsa al curry, fatto in casa|0|33|51|139|486
1677|Riz Casimir mit Kalbfleisch, zubereitet|Riz Casimir with veal, prepared|Riz casimir de veau, préparé|Riz Casimir con vitello, preparato|67|161|34|67|520
1679|Vitello tonnato ohne Garnitur|Vitello tonnato without garnish|Vitello tonnato sans garniture|Vitello tonnato senza guarnizione|0|7|121|213|823
1680|Vitello tonnato mit Garnitur|Vitello tonnato with garnish|Vitello tonnato avec garniture|Vitello tonnato con guarnizione|0|9|106|179|716
1681|Kalbsplätzli, gebraten in HOLL-Rapsöl|Veal schnitzel, pan fried in rapeseed oil HOLL|Escalope de veau, grillée à l'huile de colza HOLL|Scaloppina di vitello, cotta in olio di colza HOLL|0|0|86|268|775
1682|Mayonnaise mit Rapsöl, hausgemacht|Mayonnaise with rapeseed oil, home-made|Mayonnaise, à l'huile de colza, faite maison|Maionese, con olio di colza, fatta in casa|65|1|871|24|3260
1683|Cocktailsauce mit Rapsöl-Mayonnaise, hausgemacht|Cocktail sauce with rapeseed mayonnaise, home-made|Sauce cocktail, avec mayonnaise à l'huile de colza, faite maison|Salsa cocktail, con maionese di colza, fatta in casa|55|38|747|23|2870""",
    """1684|Tartarsauce mit Rapsöl-Mayonnaise, hausgemacht|Tartare sauce with rapeseed mayonnaise, home-made|Sauce tartare, avec mayonnaise à l'huile de colza, faite maison|Salsa tartara, con maionese di colza, fatta in casa|55|18|402|37|1580
1685|Schnitzelbrot mit Cocktailsauce|Schnitzel bread with cocktail sauce|Sandwich à l'escalope avec sauce cocktail|Sandwich con scaloppina e salsa cocktail|98|251|112|145|1100
1686|Schnitzelbrot mit Tartarsauce|Schnitzel bread with tartare sauce|Sandwich à l'escalope avec sauce tartare|Sandwich con scaloppina e salsa tartara|98|232|102|139|1020
1687|Saltimbocca, gebraten in HOLL-Rapsöl|Saltimbocca, pan fried in rapeseed oil HOLL|Saltimbocca, grillé à l'huile de colza HOLL|Saltimbocca, cotto in olio di colza HOLL|0|1|112|288|905
1692|Capuns, zubereitet|Capuns, prepared|Capuns, préparés|Capuns, preparati|67|97|104|81|692
1693|Essig|Vinegar|Vinaigre|Aceto|54|7|0|1|92
1694|Mehlomeletten mit Zimt und Zucker, zubereitet|Flour omelette with sugar and cinnamon, prepared|Crêpe au sucre et cannelle, préparée|Omelette tipo "crêpes" al zucchero con cannella, preparato|95|260|59|66|781
1695|Mehlomeletten mit Nutella, zubereitet|Flour omelette with Nutella, prepared|Crêpe au Nutella, préparée|Omelette tipo "crêpes" alla Nutella|95|303|127|67|1110
1696|Getreideflocken (Durchschnitt)|Cereal flakes (average)|Flocons de céréales (moyenne)|Fiocchi di cereali (in media)|17|635|37|115|1490
1697|Siedfleischsalat, zubereitet|Boiling meat salad, prepared|Salade de boeuf bouilli, préparée|Insalata di bollito, preparata|96|15|151|150|842
10353|Aufschnitt (Durchschnitt)|Cold cuts (average)|Charcuterie (moyenne)|Affettati (media)|66|7|240|138|1140
10377|Leber (Durchschnitt aus Rind, Kalb, Schwein), roh|Liver (average of beef, veal, pork), raw|Foie (moyenne de veau, boeuf, porc, veau), cru|Fegato (media di vitello, manzo, maiale), crudo|89|36|42|203|561
10378|Zunge (Durchschnitt aus Kalb und Rind), roh|Tongue (average of veal and beef), raw|Langue (moyenne de veau et boeuf), crue|Lingua (media di vitello e manzo), cruda|101|28|126|166|796
10406|Gipfeli (Durchschnitt)|Croissant (average)|Croissant (moyenne)|Cornetti (media)|75|404|220|78|1660
10446|Brot (Durchschnitt)|Bread (average)|Pain (moyenne)|Pane (media)|75|446|46|92|1110
10449|Pommes Frites (in HO Sonnenblumenöl frittiert), ungesalzen|French fries (deep fried in HO sunflower oil), unsalted|Pommes frites (frites dans de l'huile de tournesol HO), non salées|Patate fritte (fritte in olio di girasole HO), non salate|73|324|154|32|1200
10450|Pommes Frites (im Ofen gebacken), ungesalzen|French fries (baked in the oven), unsalted|Pommes frites (cuites au four), non salées|Patate fritte (cotte nel forno), non salate|73|326|66|38|895
10453|Fruchtwähe/-kuchen mit Blätterteig (Durchschnitt), hausgemacht|Fruit pie with puff pastry (average), homemade|Tarte aux fruits, faite maison, pâte feuilletée (moyenne)|Torta di frutta, fatta in casa, pasta sfoglia (media)|94|176|76|31|649
10454|Fruchtwähe/-kuchen mit Kuchenteig (Durchschnitt), hausgemacht|Fruit pie with cake dough (average), homemade|Tarte aux fruits, faite maison, pâte brisée (moyenne)|Torta di frutta, fatta in casa, pasta per torta (media)|94|184|74|33|660
10455|Fruchtwähe/-kuchen mit süssem Mürbeteig (Durchschnitt)|Fruit pie with sweet short pastry base (average)|Tarte aux fruits, faite  maison, pâte brisée sucrée (moyenne)|Torta di frutta, fatta in casa, pasta frolla dolce (media)|94|225|117|33|899
10456|Fruchtwähe/-kuchen (Durchschnitt), hausgemacht|Fruit pie (average), homemade|Tarte aux fruits, faite maison (moyenne)|Torta di frutta, fatta in casa (in media)|94|195|89|32|736
10457|Kochsalz mit Jod und Fluor|Table salt iodized and fluoridized|Sel de cuisine avec iode et fluor|Sale da cucina con iodio e fluoro|54|0|0|0|0
10477|Wein rot, 13.5 vol%|Wine red, 13.5 vol%|Vin rouge, 13.5 vol%|Vino rosso, 13.5 vol%|44|2|0|0|314
10478|Wein weiss, gespritzt, sauer|Wine white, spritzer, sour|Vin blanc dilué avec de l'eau gazeuse|Vino biancho diluito con acqua frizzante|44|1|0|1|149
10479|Wein weiss, gespritzt, süss|Wine white, spritzer, sweet|Vin blanc dilué avec de la limonade|Vino biancho diluito con limonata|44|46|0|1|227
10486|Calimocho (Rotwein mit Cola)|Calimocho (red wine mixed with cola)|Calimocho (Vin rouge avec cola)|Calimocho (Vino rosso con cola)|45|52|0|1|230
10532|Sardellenpaste|Anchovis paste|Crème d'anchois|Pasta di acciughe|61|2|213|198|1130
10533|Agar Agar|Agar Agar|Agar Agar|Agar Agar|102|0|2|24|641
10534|Lemon Curd|Lemon Curd|Lemon Curd|Lemon Curd|72|368|160|64|1330
10535|Dulce de Leche|Dulce de Leche|Dulce de Leche|Dulce de Leche|37|516|73|57|1250
10536|Agavensirup|Agave syrup|Sirop d'agave|Sciroppo di agave|36|762|5|1|1310
10542|Wasabi Paste|Wasabi Paste|Pâte wasabi|Pasta di wasabi|55|496|106|29|1300
10546|Polenta nera (aus Maisgriess und Buchweizenmehl), gekocht|Polenta nera (made from corn semolina and buckwheat flour,) cooked|Polenta nera, préparée|Polenta nera, preparata|34|130|48|42|475
10561|Samosa, gebacken|Somosa, baked|Samosa, cuit au four|Samosa, cotta al forno|100|325|210|68|1470
10562|Samosa, frittiert|Samosa, deep-fried|Samosa, frit|Samosa, fritta|100|306|253|64|1590
10567|Tomatenrisotto, hausgemacht|Risotto with tomatoes, homemade|Risotto aux tomates, fait maison|Risotto al pomodoro, fatto in casa|67|200|31|39|525
10582|Kohlgemüse (Durchschnitt), gekocht (ohne Zugabe von Salz und Fett)|Cabbage vegetables (average), boiled (without addition of salt and fat)|Légumes crucifères (famille des choux) moyenne, cuits (sans adjonction de sel ni de graisse)|Cavoli (media), cotti (senza aggiunta di grassi o sale)|41|31|5|21|129
12981|Béchamelsauce, hausgemacht|Béchamel sauce, home-made|Sauce Béchamel, faite maison|Salsa besciamella, fatta in casa|55|101|98|42|606
12982|Pommes Chips|Pommes Chips|Pommes chips|Pommes Chips|83|493|348|49|2240""",
    """12983|Pommes Chips fettreduziert|Potato chips fat reduced|Pommes chips à matière grasse réduite|Patatine a ridotto contenuto di grassi|83|592|221|59|1960
13258|Rind, Entrecôte, "medium" gebraten (ohne Zusatz von Fett und Salz)|Beef, entrcôte, steak, pan fried "medium" (without addition of fat and salt)|Boeuf, entrecôte, grillée "à point" (sans adjonction de graisse ni sel)|Manzo, entrecôte, cotta, cottura media (senza aggiunta di grassi o sale)|2|0|46|302|684
13262|Rind, Filet, "medium" gebraten (ohne Zustatz von Fett und Salz)|Beef, Filet, fried in oven "medium" (without addition of fat and salt)|Boeuf, filet, grillé "à point" (sans adjonction de graisse ni sel)|Manzo, filetto, cotto in padella, cottura media (senza aggiunta di grassi o sale)|2|0|40|277|619
13269|Schwein, Filet, gebraten (ohne Zusatz von Fett und Salz)|Pork, filet, pan fried (without addition of fat and salt)|Porc, filet mignon, rôti (sans adjonction de graisse ni de sel)|Maiale, filetto, cotto in padella (senza aggiunta di grassi o sale)|3|0|40|293|644
13270|Schwein, Eckstück, Plätzli, gebraten (ohne Zusatz von Fett und Salz)|Pork, round, schnitzel, pan fried (without addition of fat and salt)|Porc, noix, tranche, grillée (sans adjonction de graisse ni de sel)|Maiale, fesa francese, fettina, cotta in padella (senza aggiunta di grassi o sale)|3|0|33|330|684
13273|Lamm, Filet, "medium" gebraten (ohne Zusatz von Fett und Salz)|lamb (sheep), filet, pan fried "medium" (without addition of fat and salt)|Agneau, filet, grillé "à point" (sans adjonction de graisse ni de sel)|Agnello, filetto, cotto in padella, cottura media (senza aggiunta di grassi o sale)|1|0|48|258|617
13275|Truthahn, Brust, Schnitzel oder Geschnetzeltes, gebraten (ohne Zusatz von Fett und Salz)|Turkey, brest, schnitzel, ground, pan fried (without addition of fat and salt)|Dinde, poitrine, escalope ou émincé, grillé (sans adjonction de graisse ni de sel)|Tacchino, petto, scaloppina o sminuzzato, cotto in padella (senza aggiunta di grassi o sale)|6|0|15|318|596
13276|Poulet, Brust, Schnitzel oder Geschnetzeltes, gebraten (ohne Zusatz von Fett und Salz)|Chicken, brest (schnitzel, ground), pan fried (without addition of fat and salt)|Poulet, poitrine, escalope ou émincé, grillé (sans adjonction de graisse ni de sel)|Pollo, petto, fettina o sminuzzato, cotto in padella (senza aggiunta di grassi o sale)|6|0|8|301|542
13281|Wildfleisch (Durchschnitt), gekocht (ohne Zusatz von Fett und Salz)|Game meat (average), cooked (without addition of fat and Salt)|Gibier (moyenne), cuit (sans adjonction de graisse ni de sel)|Selvaggina (media), cotto (senza aggiunta di grassi o sale)|4|0|40|275|615
13283|Schwein, Kotelett, gebraten (ohne Zusatz von Fett und Salz)|Pork, chop, pan fried (without addition of fat and salt)|Porc, côtelette, grillée (sans adjonction de graisse ni de sel)|Maiale, cotoletta, cotta in padella (senza aggiunta di grassi o sale)|3|0|128|313|1010
13284|Schwein, Hals, Steak, gebraten (ohne Zusatz von Fett und Salz)|Pork, throat, pan fried (without addition of fat and salt)|Porc, cou, steak, grillé (sans adjonction de graisse ni de sel)|Maiale, collo, bistecca, cotto in padella (senza aggiunta di grassi o sale)|3|0|166|264|1060
13285|Schwein, Geschnetzeltes, gebraten (ohne Zusatz von Fett und Salz)|Pork, chopped, pan fried (without addition of fat and salt)|Porc, émincé, grillé (sans adjonction de graisse ni de sel)|Maiale, sminuzzato, cotto in padella (senza aggiunta di grassi o sale)|3|0|64|298|741
13289|Schwein, Haxe, geschmort (ohne zusatz von Fett und Salz)|Pork, knuckle, braised (without addition of fat and salt)|Porc, jarret, braisé (sans adjonction de graisse ni de sel)|Maiale, geretto, brasato (senza aggiunta di grassi o sale)|3|9|99|366|1000
13291|Rind, Siedfleisch, durchzogen, gekocht (ohne Zusatz von Fett und Salz)|Beef, boiling meat with fat, cooked (without addition of fat and salt)|Boeuf, bouilli entremêlé, cuit (sans adjonction de graisse ni de sel)|Manzo, per bollito, misto, bollito (senza aggiunta di grassi o sale)|2|0|189|266|1150
13292|Rind, Siedfleisch, mager, gekocht (ohne Zusatz von Fett and Salz)|Beef, boiling meat lean, cooked (without addition of fat and salt)|Boeuf, bouilli maigre, cuit (sans adjonction de graisse ni de sel)|Manzo, per bollito, magro, bollito (senza aggiunta di grassi e sale)|2|0|69|311|782
13297|Rind, Gehacktes, gebraten (ohne Zusatz von Fett und Salz)|Beef, minced, pan fried (without addition of fat and salt)|Boeuf, hâché, grillé (sans adjonction de graisse ni de sel)|Manzo, carne macinata, cotta in padella (senza aggiunta di grassi o sale)|2|0|89|326|884
13304|Lamm, Gigot, gebraten (ohne Zusatz von Fett und Salz)|Lamb, leg, roast (without addition of fat and salt)|Agneau, gigot, rôti (sans adjonction de graisse ni de sel)|Agnello, cosciotto, arrosto (senza aggiunta di grassi o sale)|1|0|98|286|849
13309|Poulet, ganz, mit Haut, gebraten (ohne Zusatz von Fett und Salz)|Chicken, whole with skin, roasted (without addition of fat and salt)|Poulet, entier avec la peau, rôti (sans adjonction de graisse ni de sel)|Pollo, intero con pelle, arrostito (senza aggiunta di grassi o sale)|6|0|103|251|807
13310|Poulet, Schenkel, mit Haut, gebraten (ohne Zusatz von Fett und Salz)|Chicken, leg with skin, roasted (without addition of fat and salt)|Poulet, cuisse avec la peau, rôtie (sans adjonction de graisse ni de sel)|Pollo, coscia con pelle, arrostita (senza aggiunta di grassi o sale)|6|0|102|239|783
13316|Kalbsplätzli, gebraten (ohne Zugabe von Fett und Salz)|Veal schnitzel, pan fried (without addition of fat and salt)|Veau, escalope, grillée (sans adjonction de graisse ni de sel)|Vitello, scaloppina, cotta in padella (senza aggiunta di grassi o sale)|0|0|16|284|542""",
    """13317|Gehacktes (Durchschnitt aus Rind, Kalb, Schwein, Poulet), gebraten (ohne Zusatz von Fett und Salz)|Minced meat (average of beef, veal, pork, chicken), pan fried (without addition of fat and salt)|Viande hachée (moyenne boeuf, veau, porc, poulet), grillée (sans adjonction de graisse ni de sel)|Carne tritata (media di manzo,vitello, maiale e pollo), cotta in padella (senza aggiunta di grassi o sale)|89|0|120|244|858
13318|Geschnetzeltes (Durchschnitt aus Rind, Kalb, Schwein, Geflügel), gebraten (ohne Zusatz von Fett und Salz)|Meat, chopped (average of beef, veal, pork, poultry), pan fried (without addition of fat and salt)|Emincé (moyenne de veau, boeuf, porc, volaille), grillé (sans adjonction de graisse ni de sel)|Spezzatino (media di manzo, vitello, maiale e pollame), cotto in padella (senza aggiunta di grassi o sale)|89|2|26|295|602
13319|Plätzli (Durchschnitt aus Geflügel, Kalb, Rind, Schwein), gebraten (ohne Zusatz von Fett und Salz)|Escalope (average of beef, veal, pork, poultry), pan fried (without addition of fat and salt)|Escalope (moyenne de volaille, veau, boeuf, porc), grillée (sans adjonction de graisse ni de sel)|Fettina (media di vitello, manzo, maiale, pollo), cotta in padella (senza aggiunta di grassi o sale)|89|2|24|297|596
13320|Leber (Durchschnitt aus Rind, Kalb, Schwein), gebraten (ohne Zusatz von Fett und Salz)|Liver (average of beef, veal, pork), pan fried (without addition of fat and salt)|Foie (moyenne de boeuf, veau, porc), grillé (sans adjonction de graisse ni de sel)|Fegato (media di vitello, manzo, maiale), cotto in padella (senza aggiunta di grassi o sale)|89|44|49|235|654
13322|Kotelett (Durchschnitt aus Kalb, Schwein, Lamm), gebraten (ohne Zusatz von Fett und Salz)|chop (average of veal, pork, lamb), pan fried (without addition of fat and salt)|Côtelette (moyenne de veau, porc, agneau), grillée (sans adjonction de graisse ni de sel)|Costoletta (media di vitello, maiale e agnello), cotta in padella (senza aggiunta di grassi o sale)|89|0|112|285|900
13324|Kalb, Nierstück, Steak, gebraten (ohne Zugabe von Fett und Salz)|Veal,steak, pan fried (without addition of fat and salt)|Veau, filet, steak, grillé (sans adjonction de graisse ni sel)|Vitello, bistecca,  cotto in padella (senza aggiunta di grassi o sale)|0|0|39|273|606
13325|Kalb, Geschnetzeltes, gebraten (ohne Zugabe von Fett und Salz)|Veal, chopped, pan fried  (without addition of fat and salt)|Veau, émincé, grillé (sans adjonction de graisse ni de sel)|Vitello, sminuzzato, cotto in padella (senza aggiunta di grassi o sale)|0|0|11|282|521
13328|Pferd, Filet, gebraten (ohne Zusatz von Fett und Salz)|Horse, filet, pan fried (without addition of fat and salt)|Cheval, filet, grillé "à point" (sans adjonction de graisse ni de sel)|Cavallo, filetto, cotto in padella (senza aggiunta di grassi o sale)|5|0|31|278|588
13329|Kaninchen (Durchschnitt), gekocht (ohne Zusatz von Fett und Salz)|Hare (Durchschnitt), cooked (without addition of fat and salt)|Lapin (moyenne), cuit (sans adjonction de graisse ni de sel)|Coniglio (media), cotto (senza aggiunta di grassi o sale)|5|0|80|261|740
13333|Rollschinken, gekocht (ohne Zusatz von Fett und Salz)|Rolled smoked ham, cooked (without addition of fat and salt)|Jambon roulé, cuit (sans adjonction de graisse ni de sel)|Prosciutto arrotolato, cotto (senza aggiunta di grassi o sale)|57|14|99|233|788
13341|Saucisson, gekocht (ohne Zusatz von Fett und Salz)|Saucisson sausage, cooked (without addition of fat and salt)|Saucisson vaudois, cuit (sans adjonction de graisse ni de sel)|Salsiccia "Saucisson", cotto (senza aggiunta di grassi o sale)|58|6|394|211|1830
13345|Fisch (Durchschnitt), Filet, gedämpft (ohne Zusatz von Fett und Salz)|Fish (average), filet, steamed (without addition of fat and salt)|Poisson (moyenne), filet, à la vapeur (sans adjonction de graisse ni de sel)|Pesce (media), filetto, al vapore (senza aggiunta di grassi o sale)|103|0|58|179|517
13349|Forelle, ganz, gekocht (ohne Zusatz von Fett und Salz)|Trout, whole, boiled (without addition of fat and salt)|Truite, entière, bouillie (sans adjonction de graisse ni de sel)|Trota, intera, bollita (senza aggiunta di grassi o sale)|20|0|54|166|483
13350|Dorsch, Filet, gedämpft (ohne Zusatz von Fett und Salz)|Cod, filet, steamed (without addition of fat and salt)|Cabillaud, filet, à la vapeur (sans adjonction de graisse ni de sel)|Merluzzo bianco, filetto, al vapore (senza aggiunta di grassi o sale)|15|0|6|170|312
13351|Flunder, Filet, gedämpft (ohne Zusatz von Fett und Salz)|Flounder, filet, steamed (without addition of fat and Salt)|Flet, filet, à la vapeur (sans adjonction de graisse ni de sel)|Passera pianuzza, filetto, al vapore (senza aggiunta di grassi o sale)|15|0|18|155|329
13354|Lachs, Zucht, Filet, gedämpft (ohne Zusatz von Fett und Salz)|Salmon, cultured, filet, steamed (without addition of fat and salt)|Saumon, élevage, filet, à la vapeur (sans adjonction de graisse ni de sel)|Salmone d'allevamento, filetto, al vapore (senza aggiunta di grassi o sale)|15|0|139|187|832
13377|Kalb, Haxe, geschmort (ohne Zugabe von Fett und Salz)|Veal, knuckle, braised (whitout addition of fat and salt)|Veau, jarret, braisé (sans adjonction de graisse ni de sel)|Vitello, geretto, brasato (senza aggiunta di grassi e sale)|0|0|43|297|664
13384|Schafmilch|Ewe's milk|Lait de brebis|Latte di  pecora|11|47|71|55|435
13385|Linse, geschält, getrocknet|Lentil, split, dried|Lentille, décortiquée, sèche|Lenticchia, decorticata, secca|26|418|15|270|1370
13386|Linse, geschält, gekocht (ohne Zugabe von Fett und Salz)|Lentil, split, cooked (without addition of fat and salt)|Lentille, décortiquée, cuite (sans adjonction de graisse ni de sel)|Lenticchie, decorticate, cotte (senza aggiunta di grassi e sale)|26|165|6|110|552
13387|Bohne (alle Arten), getrocknet|Common bean (all types), mature seed, dried|Haricot commun (tout type), grain mature, sec|Fagiolo comune (tutti tipi), seme mature, secco|26|407|15|209|1280""",
    """13388|Bohne (alle Arten), gekocht (ohne Zugabe von Fett und Salz)|Common bean (all types), mature seed, cooked (without addition of fat and salt)|Haricot commun (tout type), grain mature, cuit (sans adjonction de graisse ni de sel)|Fagiolo comuno (tutti tipi), seme mature, cotto (senza aggiunta di grassi e sale)|26|145|6|77|465
13389|Erbse, reif, getrocknet|Pea, mature seed, split, dried|Pois, grain mature, décortiqué, sec|Piselli, semi maturi, decorticati, secchi|26|519|17|213|1400
13390|Erbse, reif, getrocknet, gekocht (ohne Zusatz von Fett und Salz)|Pea, mature seed, split, cooked (wothout addition of fat and salt)|Pois, grain mature, cuit (sans adjonction de graisse ni de sel)|Piselli, semi maturi, decorticati, cotti (senza aggiunta di grassi e sale)|26|212|7|90|579
13391|Weichkäse, vollfett|Soft cheese, 45 to 54.9% fidm|Fromage affiné à pâte molle, gras|Formaggio maturato a pasta molle, grasso|40|0|237|206|1230
13392|Weichkäse, Rahm|Soft cheese, at least 55% fidm|Fromage affiné à pâte molle, à la crème|Formaggio maturato a pasta molle, alla panna|40|0|309|174|1440
13394|Quinoa, roh|Quinoa, raw|Quinoa, cru|Quinoa, cruda|32|582|66|133|1520
13395|Blanc battu, nature, mager|Blanc battu, plain, low fat|Blanc battu, nature, maigre|Blanc battu, naturale, magro|13|39|0|78|200
13396|Quinoa, gekocht (ohne Zugabe von Salz und Fett)|Quinoa, cooked (without addition of salt and fat)|Quinoa, cuit (sans adjonction de graisse ni de sel)|Quinoa, cotta (senza aggiunta di grassi e sale)|32|191|20|44|495
13397|Amaranth, Samen, roh|Amaranth, seed, raw|Amarante, grain, cru|Amaranto, seme, crudo|32|568|70|158|1580
13398|Amaranth, Samen, gekocht (ohne Zugabe von Fett und Salz)|Amaranth, seed, cooked (without addition of fat and salt)|Amarante, grain, cuit (sans adjonction de graisse ni de sel)|Amaranto, seme, cotto (senza aggiunta di grassi e sale)|32|181|21|50|500
13399|Halbentrahmte Milch 1.5% Fett, UHT|Milk, half skimmed 1.5 % fat, UHT|Lait, demi-écrémé 1.5 % mg, UHT|Latte, semiscremato 1.5% di gasso, UHT|11|48|15|32|192
13400|Federkohl, roh|Kale, raw|Chou plume, cru|Cavolo piuma, crudo|24|25|9|43|183
13401|Federkohl, gedünstet (ohne Zugabe von Salz und Fett)|Kale, stewed (without addition of salt and fat)|Chou plume, à l'étuvée (sans adjonction de sel ni de graisse)|Cavolo piuma, stufato (senza aggiunta di grasso e sale)|41|26|9|43|185
13402|Baumnussöl|Walnut oil|Huile de noix|Olio di noce|30|0|1000|0|3700
13404|Kürbiskernöl|Pumpkin seed oil|Huile de graines de courge|Olio di semi di zucca|30|0|1000|0|3700
13405|Leinöl, kaltgepresst|Flaxseed oil, cold pressed|Huile de lin, pressée à froid|Olio di semi di lino, spremuto a freddo|30|0|1000|0|3700
13406|Süsskartoffel, roh|Sweet potato, raw|Patate douce, crue|Patata dolce, cruda|73|171|1|16|344
13407|Süsskartoffel, gedämpft (ohne Zugabe von Salz)|Sweet potato, steamed (without addition of salt)|Patate douce, à la vapeur (sans adjonction de sel)|Patata dolce, al vapore (senza aggiunta di sale)|73|171|1|16|343
13413|Vanillecrème, hausgemacht, gekocht|Vanille cream, home-made, cooked|Crème à la vanille, faite maison, cuite|Crema alla vaniglia, fatta in casa, cotta|72|127|46|43|458
13416|Kuchenteig, Vollkorn (mit pflanzichem Fett), ungebacken|Cake dough, whole (with vegetable fat), raw|Pâte brisée, à la farine complète (à la graisse végétale), crue|Pasta per torta, integrale (con grasso vegetale), cruda|81|337|202|76|1500
13417|Kuchenteig, Vollkorn (mit Butter), ungebacken|Cake dough, whole (with butter), raw|Pâte brisée, à la farine complète (au beurre), crue|Pasta per torta, integrale (con burro), cruda|81|338|215|76|1550
13418|Strudelteig, ungebacken|Strudel dough, raw|Pâte à strudel, crue|Pasta per strudel, cruda|81|443|25|76|991
13419|Flammkuchenteig, ungebacken|Dough for french pizza from Alsace|Pâte à flammekueche, crue|Pasta per flammkuchen, cruda|81|399|29|75|934
13420|Bier, alkoholfrei|Beer, non-alcoholic|Bière, sans alcool|Birra, analcolica|74|49|0|4|99
13434|Malzgetränk mit Kakao, mit Vitaminen und Mineralien angereichert, Pulver|Malt drink with cocoa, with vitamin and mineral fortified, powder|Boisson au malt et cacao, enrichie en vitamines et minéraux, poudre (Moyenne de produits du commerce)|Bevanda al malto e cacao, arricchita di vitamine e minerali, polvere (Media di prodotti commerciali)|16|764|18|107|1580
13436|Energy Drink mit Koffein, Taurin und Vitaminen mit Süssstoffen|Energy Drink with caffeine, taurine and vitamins with sweetener|Energy drink, avec caféine, taurine et vitamines, avec édulcorants|Energy drink, con caffeina, taurina e vitamine, con edulcoranti|43|2|0|0|3
13437|Tofu, fest, nature (Durchschnitt)|Tofu, firm, plain (average)|Tofu, ferme, nature (moyenne)|Tofu, solido, al naturale (media)|104|29|85|147|617
13438|Tofu, seidig (weich), nature|Tofu, silken (soft), plain|Tofu, soyeux (mou), nature|Tofu, setoso (morbido), al naturale|104|15|29|50|223
13439|Pastinake, roh|Parsnip, raw|Panais, cru|Pastinaca, cruda|24|121|4|13|260
13440|Papaya, reif, roh|Papaya, ripe, raw|Papaye, mûre, crue|Papaia, matura, cruda|25|95|1|5|188
13441|Topinambur, roh|Jerusalem artichoke, raw|Topinambour, cru|Topinambur, crudo|24|40|4|24|221
13442|Topinambur, gekocht (ohne Zugabe von Salz)|Jerusalem artichoke, cooked (without addition of salt)|Topinambour, cuit (sans adjonction de sel)|Topinambur, cotto (senza agguinta di sale)|41|38|4|23|213
13443|Pastinake, gekocht (ohne Zugabe von Salz)|Parsnip, cooked (without addition of salt)|Panais, cuit (sans adjonction de sel)|Pastinaca, cotta (senza aggiunta di sale)|41|114|4|12|247
13445|Blätterteig (mit pflanzichem Fett), ungebacken|Puff pastry (with vegetable fat), raw|Pâte feuilletée (avec graisse végétale), crue|Pasta sfoglia (con grasso vegetale), cruda|81|351|243|57|1610
13446|Schinkengipfeli|Ham croissant|Croissant au jambon|Cornetto al prosciutto|105|260|209|111|1420
13447|Pestosauce, rot|Pesto sauce, red|Sauce pesto rouge|Pesto rosso|55|131|362|61|1700""",
    """13448|Getreideriegel mit Schokoladeüberzug|Cereal bar, with chocolate coating|Barre de céréales, avec enrobage de chocolat|Barretta ai cereali, con copertura di cioccolato|106|579|203|87|1930
13449|Artischocken, Herz, abgetropft (Konserve)|Artichoke, heart, canned, drained|Artichaut, coeur, en conserve, égoutté|Carciofo, cuore, in scatola, sgocciolato|41|23|3|18|114
13450|Reisgetränk, nature|Rice drink, plain|Boisson à base de riz, nature|Bevanda a base di riso, naturale|14|103|13|2|226
13451|Joghurtalternative aus Soja, nature|Yogurt substitute, soy-based, plain|Substitut de yogourt, à base de soja, nature|Sostituto dello yogurt, a base di soia, naturale|107|21|19|41|182
13452|Joghurtalternative aus Soja, nature, mit Calcium und Vitaminen angereichert|Yogurt substitute, soy-based, plain, with calcium and vitamin fortified|Substitut de yogourt, à base de soja, nature, enrichi en calcium et vitamines|Sostituto dello yogurt, a base di soia, naturale, arricchito di calcio e vitamine|107|11|21|39|168
13453|Joghurtalternative aus Soja, mit Früchten oder Aroma, gezuckert|Yogurt substitute, soy-based, with fruits or flavour, with sugar|Substitut de yogourt, à base de soja, aux fruits ou arômes, sucré|Sostituto dello yogurt, a base di soia, con frutta o aromi, con zucchero|107|111|17|36|322
13454|Joghurtalternative aus Soja, mit Früchten oder Aroma, gezuckert, mit Calcium und Vitaminen angereichert|Yogurt substitute, soy-based. with fruit or flavour, with sugar, with calcium and vitamins fortified|Substitut de yogourt, à base de soja, aux fruits ou arômes, sucré, enrichi en calcium et vitamines|Sostituto dello yogurt, a base di soia, con frutta o aromi, con zucchero, arricchito di calcio e vitamine|107|129|23|30|359
13455|Balsamicoessig|Balsamic vinegar|Vinaigre balsamique|Aceto balsamico|54|258|3|7|544
13456|Sojasauce|Soy sauce|Sauce soja|Salsa di soia|55|41|6|81|236
13457|Chia-Samen|Chia seed|Graine de chia|Semi di chia|22|18|341|214|1980
13458|Kokosnussmilch|Coconut milk|Lait de coco|Latte di cocco|12|31|213|24|884
13459|Pestosauce, grün|Pesto sauce, green|Pesto vert|Pesto verde|55|66|425|56|1800
13460|Burger mit Poulet|Chickenburger|Burger au poulet|Hamburger di pollo|108|238|110|127|1040
13461|Burger mit Fisch|Fishburger|Burger au poisson|Hamburger di pesce|108|267|115|122|1100
13462|Teigwaren, frisch, gefüllt mit Fleisch, gekocht (ohne Zugabe von Fett und Salz)|Pasta, fresh, filled with meat, cooked|Pâtes fraiches, farcies à la viande, cuites|Pasta fresca, con ripieno di carne, cotta|68|251|47|69|734
13463|Tomate, getrocknet|Tomato, dried|Tomate, séchée|Pomodoro, secco|38|435|30|141|1190
13464|Senf|Mustard|Moutarde|Senape|55|38|77|71|513
13465|Energy Drink mit Koffein, Taurin und Vitaminen, gezuckert|Energy Drink with caffeine, taurine and vitamins, with sugar|Energy drink, avec caféine, taurine et vitamines, sucré|Energy drink, con caffeina, taurina e vitamine, con zucchero|42|104|0|0|176
13466|Alge, Nori, getrocknet|Seaweed, Nori, dried|Algue, Nori, séchée|Alghe, Nori, secche|38|105|16|315|1060
13477|Rhabarberkompott, gezuckert|Rhubarb compote, with sugar|Compote de rhubarbe, sucrée|Composta di rabarbaro, con zucchero|53|188|2|7|357
13486|Kandierte Kastanien|Candied chestnut|Marron glacé|Marron glacé|78|755|5|9|1340
13488|Getreideriegel, ohne Ueberzug und Füllung|Cereal bar, without cover and filling|Barre de céréales, sans enrobage ni garniture|Barretta ai cereali, senza copertura o ripieno|106|640|130|82|1760
13489|Teigwaren, frisch, gefüllt mit Spinat und Ricotta, roh|Pasta, fresh, filled with spinach and ricotta, raw|Pâtes fraîches, farcies aux épinards et à la ricotta, crues|Pasta fresca, con ripieno di spinaci e ricotta, cruda|68|300|57|87|891
13490|Tomate, getrocknet, in Öl eingelegt, abgetropft|Tomato, dried, in oil, drained|Tomate, séchée, à l'huile, égouttée|Pomodoro, secco, sott'olio, sgocciolato|38|134|117|43|778
13498|Teigwaren, frisch, gefüllt mit Spinat und Ricotta, gekocht (ohne Zugabe von Fett und Salz)|Pasta, fresh, filled with spinach and ricotta, cooked (without addition of fat and salt)|Pâtes fraîches, farcies aux épinards et à la ricotta, cuites (sans adjonction de graisse ni de sel)|Pasta fresca, con ripieno di spinaci e ricotta, cotta (senza aggiunta di grasso e sale)|68|245|48|74|738
13501|Quark, mit Früchten, gezuckert|Curd, with fruits, with sugar|Séré, aux fruits|Quark, alla frutta|13|141|24|84|471
13502|Salatsauce, italienisch|Salad dressing, italienisch style|Sauce à salade, italienne|Salsa per insalata, italiana|93|49|321|1|1270
13503|Salatsauce, französisch|Salad dressing, french style|Sauce à salade, française|Salsa per insalata, francese|93|45|374|14|1480
13880|Ananassaft|Pineapple juice|Jus d'ananas|Succo d'ananas|109|121|1|4|218
13882|Granatapfel, roh|Pomegranate, raw|Grenade, crue|Melagrana, cruda|25|143|12|14|342
13883|Litschi, roh|Litchi, raw|Litchi, cru|Litchi, crudo|25|161|3|11|327
13884|Mango, getrocknet|Mango, dried|Mangue, séchée|Mango, secco|29|611|22|29|1240
13907|Kokoswasser|Coconut water|Eau de noix de coco|Acqua di cocco|110|45|0|1|79
13918|Maniok, Wurzelknolle, roh|Manioc, tuber, raw|Manioc, racine, crue|Manioca, radice, cruda|73|363|3|14|666
13924|Weichkäse aus Ziegenmilch|Soft goat's cheese|Fromage de chèvre, à pâte molle|Formaggio di capra, a pasta molle|40|0|233|184|1170
13926|Ziegenfrischkäse, zum Streichen|Fresh goat's cheese, spreadable|Fromage de chèvre frais, tartinable|Formaggio fresco di capra, spalmabile|13|24|122|106|673
13937|Barbecue Grillsauce|Barbecue sauce|Sauce barbecue|Salsa barbecue|55|303|6|6|556
13939|Worcester Sauce|Worcestershire sauce|Sauce Worcester|Salsa Worcester|55|294|1|14|528
13951|Zitronenschale|Lemon peel|Citron, écorce|Scorza di limone|25|54|3|15|213
13956|Birnendicksaft|Thickened pear juice|Jus de poire concentré|Succo di pere concentrato|36|810|17|31|1490
13959|Cornet Glace|Ice cream cone|Cornet glacé|Cono gelato|59|378|135|34|1220""",
    """13960|Glaceriegel oder Stängel (Rahmglace) mit Schokoladeüberzug|Ice cream bar or stick, chocolate coated|Barre ou batonnet de crème glacée, enrobé de chocolat|Gelato, barretta o bastoncino, ricoperto di cioccolato|59|358|214|51|1500
13976|Forelle, geräuchert|Trout, smoked|Truite, fumée|Trota, affumicata|20|0|93|234|741
13977|Miesmuschel, gekocht|Mussel, cooked|Moule, cuite|Cozza, cotta|62|51|21|172|457
13978|Sardine, in Tomatensauce, Konserve|Sardine, in tomatosauce, canned|Sardine à la sauce tomate, en conserve|Sardina, in salsa di pomodoro, in scatola|15|9|108|185|738
13997|Guacamole, abgepackt|Guacamole, pre-packaged|Guacamole, préemballé|Guacamole, preconfezionata|55|59|165|22|792
14002|Gazpacho|Gazpacho|Gazpacho|Gazpacho|56|34|16|7|137
14003|Tzatziki|Tzatziki|Tzatziki|Tzatziki|55|38|109|61|571
14007|Florentiner|Florentine|Florentin|Florentin (biscotto)|77|507|287|93|2140
14008|Cookie, Schokolade|Chocolate cookie|Cookie au chocolat|Cookie al cioccolato|77|590|259|65|2100
14016|Waffel, frisch|Waffle, fresh|Gaufre, fraîche|Cialda, fresca|18|361|134|80|1260
14023|Tiramisu|Tiramisu|Tramisu|Tiramisù|95|304|98|43|1010
14024|Cheeseburger|Cheeseburger|Cheeseburger|Cheeseburger|108|243|142|132|1180
14025|Hamburger, doppelt|Hamburger, double|Hamburger, double|Hamburger, doppio|108|247|121|119|1080
14035|Schümliguetzli|Chocolate meringues|Meringue (petite) au cacao|Schiumini|77|835|99|42|1880
14038|Schoggibrötli|Bread roll with chocolate|Petit pain au lait, avec pépites de chocolat|Panino al cioccolato|18|497|143|86|1540
14039|Schümliguetzli mit Schokolade|Chocolate meringues with chocolate base|Meringue (petite), avec nappage de chocolat|Schiumini al cioccolato|77|715|194|52|2040
14043|Mürbeteig (mit Butter), süss, ungebacken|Short pastry base (with butter), sweet, raw|Pâte brisée sucrée (au beurre), crue|Pasta frolla (con burro), dolce, cruda|81|458|229|78|1770
14044|Mürbeteig (mit Butter), süss, gebacken|Short pastry base (with butter), sweet, baked|Pâte brisée sucrée (au beurre), cuite|Pasta frolla (con burro), dolce, cotta al forno|81|573|286|98|2210
14045|Mürbeteig (mit pflanzlichem Fett), süss, gebacken|Short pastry base (with vegetable fat), sweet, baked|Pâte brisée sucrée (à la graisse végétale), cuite|Pasta frolla (con grasso vegetale ), dolce, cotta al forno|81|584|249|80|2070
14050|Malzgetränk mit Kakao, mit Vitaminen und Mineralien angereichert, zubereitet (mit Milch)|Malt drink with cocoa, with vitamin and mineral fortified, prepared (with milk)|Boisson au  malt et cacao, enrichie en vitamines et minéraux, préparée (avec du lait)|Bevanda al malto e cacao, arricchita di vitamine e minerali, preparata (con latte)|111|97|29|37|336
14052|Plätzli (Durchschnitt aus Rind, Kalb, Schwein, Geflügel), paniert, gebraten|Escalope (average of beef, veal, pork, poultry), breaded, fried|Escalope (moyenne de volaille, veau, boeuf, porc), panée, sautée|Fettina (media di vitello, manzo, maiale, pollo), impanata e preparata|89|102|102|239|962
14054|Maniok, Wurzelknolle, gekocht (ohne Zugabe von Salz)|Manioc, tuber, cooked (without addition of salt)|Manioc, racine, cuite (sans adjonction de sel)|Manioca, radice, cotta (senza aggiunta di sale)|73|338|3|14|622
14055|Hummus|Hummus|Houmous|Hummus|55|91|140|73|846
14056|Croque Monsieur|Croque Monsieur, Hot Sandwich with cheese and ham|Croque Monsieur|Croque Monsieur|98|266|94|164|1090
14060|Fasnachtschüechli|Carnival pastry|Merveilles de carnaval|Chiacchiere di carnevale|18|517|329|115|2310
14061|Frühlingsrolle, frittiert|Spring roll, deep fried|Rouleau de printemps, frit|Involtino primavera, fritto|100|231|112|65|938
14066|Falafel, frittiert (in HOLL Rapsöl frittiert)|Falafel (deep fried in HOLL rapeseed oil)|Falafel, frit (à l'huile de colza HOLL)|Falafel, fritto (in olio di colza HOLL)|112|269|79|84|960
14067|Petit Beurre, Vollkorn|Petit beurre, wholemeal cookie|Petit-beurre, complet|Petit Beurre, integrale|77|653|127|96|1790
14068|Dörrbohne, eingeweicht, gedämpft (ohne Zugabe von Salz)|Green bean, dried, soaked, steamed (without addition of salt)|Haricot vert sec, mis à tremper, cuit à la vapeur (sans adjonction de sel)|Fagiolini verdi secchi, messi a bagno, cotti al vapore (senza aggiunta di sale)|41|101|5|48|321
14074|Petit Beurre|Petit Beurre, cookie|Petit-beurre|Petit Beurre|77|702|124|87|1820
14077|Ruchbrot (mit jodiertem Kochsalz)|Brown bread (with iodized salt)|Pain bis (avec sel iodé)|Pane bigio (con sale iodato)|75|443|12|95|992
14078|Halbweissbrot (mit jodiertem Kochsalz)|Semi-white bread (with iodized salt)|Pain mi-blanc (avec sel iodé)|Pane semi-bianco (con sale iodato)|75|464|11|94|1020
14086|Salz, Meersalz, Standard, weiss, ohne zugesetztes Jod und Fluor|Salt, sea salt, standard, white, without iodine and fluoride added|Sel, de mer, standard, blanc, sans adjonction d'iode et fluor|Sale, marino, standard, bianco, senza aggiunta di iodio e fluoro|54|0|0|0|0
14087|Salz, Meersalz, Fleur de sel|Salt, sea salt, fleur de sel|Sel, de mer, fleur de sel|Sale, marino, fiore di sale|54|0|0|0|0
14088|Salz, Himalayasalz|Salt, himalaya salt|Sel, de l'Himalaya|Sale, dell'Himalaya|54|0|0|0|0
14089|Schweinsbratwurst, gebraten (ohne Zusatz von Fett und Salz)|Pork sausage, grilled (without addition of fat and salt)|Saucisse à rôtir de porc, grillée (sans adjonction de sel ni de graisse)|Salsiccia da arrostire di maiale, alla griglia (senza aggiunta di grassi o sale)|58|6|223|198|1170
14090|Tofu, geräuchert (Durchschnitt)|Tofu, smoked (average)|Tofu, fumé (moyenne)|Tofu, affumicato (media)|104|29|95|164|684
14091|Hanföl|Hempseed oil|Huile de chanvre|Olio di canapa|30|0|1000|0|3700
14092|Erdnuss, geröstet, gesalzen|Peanut, roasted, salted|Cacahuète, grillée, salée|Arachide, tostata, salata|21|150|500|262|2610
14093|Ahornsirup|Maple syrup|Sirop d'érable|Sciroppo d'acero|36|672|2|0|1150""",
    """14094|Ananas in Ananassaft, Konserve, abgetropft|Pineapple in pineapple juice, canned, drained|Ananas, au jus d'ananas, en conserve, égoutté|Ananas, in succo d'ananas, in scatola, sgocciolato|53|136|1|5|255
14095|Ananas in Ananassaft, Konserve, nicht abgetropft|Pineapple in pineapple juice, canned, not drained|Ananas, au jus d'ananas, en conserve, non égoutté|Ananas, in succo d'ananas, in scatola, non sgocciolato|53|136|1|4|249
14096|Ananas mit Süssungsmittel, Konserve, abgetropft|Pineapple with sweetener, canned, drained|Ananas, avec édulcorant, en conserve, égoutté|Ananas, con edulcorante, in scatola, sgocciolata|53|94|1|5|179
14097|Aprikose mit Süssungsmittel, Konserve, abgetropft|Apricot with sweetener, canned, drained|Abricot, avec édulcorant, en conserve, égoutté|Albicocca, con edulcorante, in scatola, sgocciolata|53|82|1|9|172
14098|Birne mit Süssungsmittel, Konserve, abgetropft|Pear with sweetener, canned, drained|Poire, avec édulcorant, en conserve, égouttée|Pera, con edulcorante, in scatola, sgocciolata|53|99|3|5|210
14101|Heidelbeere, gefriergetrocknet|Blueberry, freeze-dried|Myrtille, lyophilisée|Mirtillo, liofilizzato|29|564|44|61|1420
14104|Knuspermüeslimischung, gezuckert (Durchschnitt)|Müeslimix, crunchy, sweetened (average)|Mélange pour muesli croquant, sucré (moyenne)|Miscela per muesli croccante, zuccherata (media)|84|588|159|94|1810
14107|Sesamöl|Sesame oil|Huile de sésame|Olio di sesamo|30|0|1000|0|3700
14108|Haselnussöl|Hazelnut oil|Huile de noisette|Olio di nocciole|30|0|1000|0|3700
14109|Toastbrot,dunkel oder Mehrkorn|Bread for toasting, dark or multigrain|Pain de mie, foncé ou multicéréales|Pane per toast, scuro o multicereali|75|456|47|91|1150
14112|Gehacktes/Geschnetzeltes/Pätzli, vegetarisch aus Mykoprotein, roh|Minced/pieces/escalope, vegetarian, based on mycoprotein, raw|Emincé/haché/escalope, végétarien, à base de mycoprotéine, cru|Sminuzzato/macinato/scaloppina, vegano, a base di mycoproteina, crudo|113|16|23|134|386
14113|Mandelgetränk, nature|Almond drink, plain|Boisson à base d'amande, nature|Bevanda a base di mandorla, naturale|14|13|26|11|139
14114|Hafergetränk, nature|Oat drink, plain|Boisson à base d'avoine|Bevanda a base di avena, naturale|14|78|15|5|197
14115|Burger, vegan aus Soja-oder Erbsenprotein, roh|Burger, vegan, based on soy or pea protein, raw|Burger, végétalien, à base de protéines de soja ou de pois, cru|Burger, vegano, a base di proteine di soia o pisello, crudo|113|41|111|180|821
14117|Madeleine (mit Pflanzenöl)|Madeleine biscuit (with vegetable oil)|Madeleine (à l'huile végétale)|Dolcetti (Maddalena) (con olio vegetale)|18|551|200|79|1820
14118|Seitan|Seitan|Seitan|Seitan|104|30|72|280|812
14119|Tofu, fest, nature (hergestellt mit Nigari)|Tofu, ferm, plain (produced with nigari)|Tofu, ferme, nature (produit avec du nigari)|Tofu, solido, al naturale (prodotto con nigari)|104|29|85|147|617
14120|Tofu, fest, nature (hergestellt mit Calciumsalz)|Tofu ferm, plain (produced with calcium salt)|Tofu, ferme, nature (produit avec un sel de calcium)|Tofu, solido, al naturale (prodotto con sale di calcio)|104|29|85|147|617
14121|Tofu, geräuchert (hergestellt mit Nigari)|Tofu, smoked (produced with nigari)|Tofu, fumé (produit avec du nigari)|Tofu, affumicato (prodotto con nigari)|104|29|95|164|684
14122|Tofu, geräuchert (hergestellt mit Calciumsalz)|Tofu, smoked (produced with calcium salt)|Tofu, fumé (produit avec un sel de calcium)|Tofu, affumicato (prodotto con sale di calcio)|104|29|95|164|684
14123|Knuspermüeslimischung, angereichert mit Vitaminen und Mineralien|Muesli mix, crunchy, fortified with vitamin and mineral|Mélange pour muesli coquant, enrichi en vitamines et minéraux|Miscela per muesli croccante, arricchita con vitamine e minerali|84|634|119|103|1770
14124|Kokosnussgetränk, nature|Coconut drink, plain|Boisson à base de noix de coco, nature|Bevanda a base di cocco, naturale|14|28|10|4|92
14126|Vollmilch, standardisiert, 3.5% Fett, UHT|Whole milk, 3.5 % Fat, UHT|Lait entier, standardisé, 3.5 % de matière grasse, UHT|Latte intero, standardizzato, 3.5 % di grasso, UHT|11|50|35|32|271
14129|Sojagetränk, nature, mit Calcium and Vitaminen angereichert|Soya drink, plain, with calcium and vitamin fortified|Boisson à base de soja, nature, enrichie en calcium et vitamines|Bevanda a base di soia, naturale, arricchita di calcio e vitamine|14|15|21|36|168
14130|Hafergetränk, nature mit Calcium und Vitaminen angereichert|Oat drink, plain, with calcium and vitamin fortified|Boisson à base d'avoine, nature, enrichie en calcium et vitamines|Bevanda a base di avena, naturale, arricchita di calcio e vitamine|14|78|15|5|202
14131|Mandelgetränk, nature, mit Calcium und Vitaminen angereichert|Almond drink, plain, with calcium and vitamin fortified|Boisson à base d'amande, nature, enrichie en calcium et vitamines|Bevanda a base di mandorla, naturale, arricchita con calcio e vitamine|14|13|26|11|139
14132|Kokosnussgetränk, nature mit Calcium und Vitaminen angereichert|Coconut drink, plain with calcium and vitamin fortified|Boisson à base de noix de coco, nature, enrichie en calcium et vitamines|Bevanda a base di cocco, naturale, arricchita di calcio e vitamine|14|28|10|4|92
14133|Reisgetränk, nature mit Calcium angereichert|Rice drink, plain with calcium fortified|Boisson à base de riz, nature, enrichie en calcium|Bevanda a base di riso, naturale, arricchita di calcio|14|103|13|2|226
14135|Joghurt-Butter|Yogurt butter|Beurre au yogourt|Burro allo yogurt|9|15|657|12|2480
14136|Mais-Bällchen, knusprig mit Honig|Corn balls, crispy with honey|Billes de maïs, croustillantes, au miel|Palline di mais, croccante, con miele|84|835|15|59|1610
14137|Puffreis, knusprig|Puffed rice, crispy|Riz soufflé, croustillant|Riso soffiato, croccante|84|860|15|63|1640""",
    """14138|Getreide-Flakes aus Vollkornweizen und Reis, nature|Cereal flakes from wholemeal wheat and rice, plain|Pétales de céréales, à base de blé complet et de riz, nature|Fiocchi di cereali croccanti, a base di frumento integrale e riso, naturale|84|807|15|85|1620
14139|Gepuffter Weizen mit Honig oder andere Zuckerarten|Puffed wheat with honey or other sugars|Blé soufflé, au miel ou autres sucres|Frumento soffiato, con miele o altri zuccheri|84|782|22|84|1600
14141|Gepufftes oder extrudiertes Getreide mit Kakao oder Schokolade|Puffed or extruded cereals with cocoa or chocolate|Céréales soufflées ou extrudées, au cacao ou chocolat|Cereali soffiati o estrusi, con cacao o cioccolato|84|766|28|89|1610
14143|Getreide-Kissen, gefüllt mit Schokolade und Haselnuss|Cereal bites, filled with chocolate and hazelnuts|Coussinets de céréales, fourrés chocolat noisette|Fagottini di cereali, ripieni con cioccolato e nocciole|84|666|161|63|1870
14144|Cornflakes mit Zucker glasiert|Corn flakes with sugar coated|Cornflakes, glacés au sucre|Cornflakes, glassati con zucchero|84|860|9|57|1620
14145|Gehacktes, vegan aus Soja-oder Erbsenprotein, roh|Minced meat substitute, vegan,  based on soy or pea protein, raw|Haché, végétalien, à base de protéines de soja ou de pois, cru|Macinato, vegano, a base di proteine di soia o pisello, crudo|113|50|84|148|695
14146|Geschnetzeltes, vegan aus Soja-oder Erbsenprotein, roh|Chopped/pulled meat substitute, vegan, based on soy or pea protein, raw|Emincé, végétalien, à base de protéines de soja ou de pois, cru|Sminuzzato, vegano, a base di proteine di soia o pisello, crudo|113|35|33|207|582
14147|Soja, texturiert (Granulat, Schnetzel), trocken|Soya, textured (pieces, minced), dried|Soja texturé (granulés, émincé), sec|Soia testurizzata (sminuzzata, granulata), secca|104|90|44|499|1350
14148|Nugget, vegan, aus Pflanzenproteinen, roh|Nugget, vegan, based on plant protein, raw|Nugget, végétalien, à base de protéines végétales, cru|Nugget, vegano, a base di proteine vegetali, crudo|113|197|109|155|1040
14149|Wurst, vegan, aus Tofu oder Sojaeiweiss|Sausage, vegan, made from tofu or soy protein|Saucisse, végétalienne, à base de tofu ou de protéines de soja|Salsiccia, vegana, a base di tofu o di proteine di soia|113|57|163|134|952
14150|Wurst, vegan, aus Seitan oder Weizeneiweiss|Sausage,vegan, made from seitan or wheat protein|Saucisse, végétalienne, à base de seitan ou de protéines de blé|Salsiccia, vegana, a base di seitan o di proteine del grano|113|75|105|291|1050
14151|Käsealternative, aus Kokosöl und Stärke|Cheese substitute, made from coconut oil and starch|Substitut de fromage, à base d'huile de coco et d'amidon|Sostituto del formaggio a base di olio di cocco e amido|107|212|201|3|1130
14152|Käsealternative, aus Cashewnuss|Cheese substitute, made from cashew nut|Substitut de fromage, à base de noix de cajou|Sostituto del formaggio, a base di anacardi|107|152|353|145|1830
14153|Getreide-Flakes aus Vollkornweizen und Reis mit Schokolade|Cereal flakes from wholemeal wheat and rice with chocolate|Pétales de céréales, à base de blé complet et de riz, au chocolat|Fiocchi di cereali croccanti, a base di frumento integrale e riso, con cioccolato|84|762|66|81|1720
14154|Getreide-Flakes aus Vollkornweizen und Reis mit roten Früchten|Cereal flakes from wholemeal wheat and rice with red fruits|Pétales de céréales, à base de blé complet et de riz, avec fruits rouges|Fiocchi di cereali croccanti, a base di frumento integrale e riso, con frutti rossi|84|795|16|84|1600
14158|Pizzateig (mit Olivenöl), gebacken|Pizza dough (with olive oil), baked|Pâte à pizza (à l'huile d'olive), cuite au four|Pasta per pizza (con olio di oliva), cotta al forno|81|479|41|82|1120
14160|Edamame (unreife Sojabohne), geschält, gefroren|Edamame (immature soy bean), shelled, frozen|Edamame (fève de soja, immature), écossé, congelé|Edamame (fagioli di soia, immaturi), decorticato, congelato|114|51|74|115|597
14161|Spargel, weiss, roh|Asparagus, with, raw|Asperge, blanche, crue|Asparago, bianco, crudo|24|25|3|24|109
14162|Spargel, grün, roh|Asparagus, green, raw|Asperge, verte, crue|Asparago, verde, crudo|24|31|3|19|111
14167|Tofu, fest, nature (Durchschnitt), gebraten (ohne Zugabe von Fett und Salz)|Tofu, firm, plain (average), roasted (without addition of fat and salt)|Tofu, ferme, nature (moyenne), grillé (sans adjonction de graisse ni de sel)|Tofu, solido, al naturale (media), cotto in padella (senza aggiunta di grassi o sale)|104|36|89|180|703
14168|Tofu, geräuchert (Durchschnitt), gebraten (ohne Zugabe von Fett und Salz)|Tofu, smoked (average), roasted (without addition of fat and salt)|Tofu, fumé (moyenne), grillé (sans adjonction de graisse ni de sel)|Tofu, affumicato (media), cotto in padella (senza aggiunta di grassi o sale)|104|32|88|175|680
14170|Joghurtalternative aus Kokosnuss, nature|Yogurt substitute, based on coconut, plain|Substitut de yogourt, à base de noix de coco, nature|Sostituto dello yogurt, a base di cocco, naturale|107|50|76|7|381
14171|Joghurtalternative aus Mandel, nature|Yogurt substitute, based on almond, plain|Substitut de yogourt, à base d'amande, nature|Sostituto dello yogurt, a base di mandorla, naturale|107|48|40|13|252
14172|Joghurtalternative aus Kokosnuss, mit Früchten oder Aroma, gezuckert|Yogurt substitute, based on coconut, with fruits or flavour, with sugar|Substitut de yogourt, à base de noix de coco, aux fruits ou aromatisé, sucré|Sostituto dello yogurt, a base di cocco, con frutta o aromi, con zucchero|107|123|59|7|445
14174|Joghurtalternative aus Mandel, mit Früchten oder Aroma, gezuckert|Yogurt substitute, almond based, with fruits or flavour, with sugar|Substitut de yogourt, à base d'amande, aux fruits ou aromatisé, sucré|Sostituto dello yogurt, a base di mandorla, con frutta o aromi, con zucchero|107|103|54|23|415""",
    """14180|Spätzli, gekocht, abgetropft, hausgemacht|Spätzli, cooked, drained, homemade|Spätzli, cuits, égouttés, faits maison|Spätzli, cotti, sgocciolati, fatto in casa|32|242|23|67|619
14183|Kalbsbratwurst, gebraten (ohne Zusatz von Fett und Salz)|Sausage, veal, grilled (without addition of fat and salt)|Saucisse de veau, grillée (sans adjonction de graisse ni de sel)|Salsiccia di vitello (senza aggiunta di grassi o sale)|66|13|194|130|961
14184|Spätzli gebraten mit Butter|Spätzli, fried with butter|Spätzli, rôtis au beurre|Spätzli, arrostiti con burro|32|262|69|73|836
14191|Couscous-Körner (vorgekochtes Hartweizengriess), gekocht (ohne Zugabe von Fett und Salz)|Couscous (precooked durum wheat semolina), cooked (without addition of fat and salt)|Graine de couscous (semoule de blé dur précuite), cuite (sans adjonction de graisse ni de sel)|Couscous (granelli di semola di grano duro precotta), cotto (senza aggiunta di grassi o sale)|32|310|10|50|667
14192|Hartweizen, vorgekochtes geschältest Korn, gekocht (ohne Zugabe von Salz und Fett)|Durum wheat, precooked hulled grain, cooked (without addition of fat and salt)|Blé dur, grain précuit et décortiqué, cuit (sans adjoncton de graisse ni de sel)|Grano duro, grano precotto e decorticato, cotto (senza aggiunta di grassi o sale)|32|274|9|59|630
14193|Gemüse (Durchschnitt), gekocht (ohne Zugabe von Salz und Fett)|Vegetables (average), boiled (without addition of salt and fat)|Légumes (moyenne), cuits|Verdura (media), cotta|41|40|3|12|116
14197|Kartoffelgnocchi, gekocht|Potato gnocchi, cooked|Gnocchi de pommes-de-terre, cuits|Gnocchi di patate, cotti|73|336|21|50|748
14198|Spätzli gebraten (ohne Zugabe von Fett und Salz)|Spätzli, fried (without added fat and salt)|Spätzli, grillés (sans adjonction de graisse ni de sel)|Spätzli, arrostiti (senza aggiunta di grassi o sale)|32|278|26|77|711
14200|Rollgerste, gekocht in Salzwasser (unjodiert)|Pearl barley, cooked in salted water (uniodised)|Orge perlé, cuit à l'eau salée (sel non iodé)|Orzo perlato, cotto in acqua salata (sale non iodato)|32|255|8|36|567
14204|Joghurt mit Rahm, nature|Yogurt with cream, plain|Yogourt à la crème, nature|Yogurt alla panna, al naturale|10|43|92|36|474
14205|Joghurt mit Rahm, mit Früchten oder Aroma, gezuckert|Yogurt with cream, with fruits or flavour, sweetened|Yogourt à la crème, aux fruits ou aromatisé, sucré|Yogurt alla panna, alla frutta o aromatizzato, zuccherato|10|125|83|33|578
14206|Rahmglace, Aroma|Ice cream, with flavor|Crème glacée, avec arome|Gelato alla panna, con aromi|59|242|179|41|1160
14207|Frischkäsezubereitung zum Streichen (rund 20% Fett), nature|Spreadable cream cheese preparation (around 20 % fat), plain|Préparation au fromage frais, à tartiner (~20% de graisse), nature|Preparato di formaggio fresco, spalmabile (~20% di grassi), naturale|48|14|212|75|936
14208|Flammkuchenteig, gebacken|Dough for french pizza from Alsace, baked|Pâte à flammekueche, cuite|Pasta per flammkuchen, cotta al forno|81|463|34|87|1090
14213|Grissini|Grissini|Grissini|Grissini|33|699|101|118|1790
14214|Kakaogetränk, gezuckert, Pulver|Chocolate drink, with sugar, powder|Boisson au cacao, sucrée, poudre|Bevanda al cacao, con zucchero, polvere|16|785|34|65|1630
14219|Erbse, grün, tiefgekühlt|Green pea, frozen|Petit pois, surgelé|Pisello, surgelato|114|108|7|53|342
14220|Kakaogetränk, gezuckert, zubereitet (mit Milch)|Cocoa beverage, with sugar, prepared (with milk)|Boisson au cacao, sucrée, préparée (avec du lait)|Bevanda al cacao, con zucchero, preparata (con latte)|115|100|30|34|342
14221|Wienerli im Teig|Wienerli (Swiss sausage) in pastry|Saucisse de Vienne en cage|Salsiccia viennese in crosta|108|135|201|107|1160
14223|Sojagetränk, Schokolade|Soy drink, chocolate|Boisson à base de soja, au chocolat|Bevanda a base di soia, al cioccolato|14|85|26|38|319
14230|Schokoladenkuchen, feucht, hausgemacht|Chocolate fondant|Gâteau au chocolat moelleux, fait maison|Torta al cioccolato, morbida, fatta in casa|79|446|328|63|2090
14231|Tarte au citron|Tarte au citron|Tarte au citron|Torta al limone|79|311|118|63|1080
14233|Donut mit Schokoladen-Glasur|Donut with chocolate glaze|Donut, nappé de chocolat|Ciambella, al cioccolato|18|440|176|64|1520
14237|Rind, Gehacktes, roh|Beef, minced, raw|Boeuf, haché, cru|Manzo, carne macinata, cruda|2|0|146|192|865
14238|Erdnuss, geröstet, ohne Salz|Peanut,grilled, without salt|Cacahuète, grillée, sans sel|Arachide, tostata, senza sale|21|113|519|268|2640
14239|Ingwer, roh|Ginger, root, raw|Gingembre, racine, crue|Zenzero, radice, crudo|54|34|11|11|139
14240|Rahmspinat, gekocht|Spinach in cream sauce, cooked|Epinards à la crème, cuits|Spinaci alla panna, cotti|114|40|38|29|271
14248|Griessköpfli mit Zucker|Semolina pudding with sugar|Flan de semoule, sucré|Sformato di semolino con zucchero|72|182|29|44|496
14250|Hackplätzli (Rind), hausgemacht, gebraten (ohne Zugabe von Fett)|Burger patty (beef), homemade, pan fried (without added fat)|Steak haché (boeuf), fait maison, grillé (sans adjonction de graisse)|Burger (solo la carne, manzo), fatto in casa, grigliato (senza aggiunta di grassi)|2|65|120|183|870
14251|Tempeh, nature|Tempeh, plain|Tempeh, nature|Tempeh, al naturale|104|79|47|176|657
14255|Risotto mit Käse, hausgemacht|Risotto with cheese, homemade|Risotto avec fromage, fait maison|Risotto con formaggio, fatto in casa|31|232|37|42|606
14258|Kartoffel, ungeschält, im Ofen gebacken (ohne Zugabe von Fett und Salz)|Potatoe, with skin, baked (without addition of fat and salt)|Pomme de terre, avec peau, cuite au four (sans adjonction de graisse ni de sel)|Patata, con buccia, cotta al forno (senza aggiunta di grassi o sale)|73|207|2|25|423
14259|Kartoffel, früh, ungeschält, im Wasser gekocht (ohne Salz)|Potato, new, with skin, boiled (without salt)|Pomme de terre nouvelle, avec peau, cuite à l'eau (sans sel)|Patata novella, con buccia, bollita (senza sale)|73|136|1|18|280""",
    """14262|Süsskartoffel, im Ofen gebacken (ohne Zubage von Fett und Salz)|Sweet potato, baked (without addition of fat and salt)|Patate douce, cuite au four (sans adjonction de graisse ni de sel)|Patata dolce, cotta al forno (senza aggiunta di grassi o sale)|73|211|1|19|424
14266|Mehlomelette mit Apfelmus, zubereitet|Flour omelette with apple, prepared|Crêpe à la compote de pomme, préparée|Omelette tipo "crêpes" con purea di mele, preparata|95|167|32|35|472
14267|Erdnuss mit Schokoladeüberzug|Peanut, chocolate coated|Cacahuète enrobée de chocolat|Arachide ricoperta di cioccolato|78|559|250|95|2080
14269|Rosmarin, getrocknet|Rosemary, dried|Romarin, sec|Rosmarino, secco|27|215|152|49|1350
14270|Fruchtwähe/-kuchen|Fruit tart|Tarte aux fruits|Torta di frutta|79|268|87|36|852
14273|Joghurt-Salatsauce, hausgemacht|Salad dressing with yogurt, home-made|Sauce à salade au yogourt, faite maison|Salsa per insalata, con yogurt, fatta in casa|93|79|269|22|1170
14277|Vollkornreiswaffel mit süssem Überzug|Wholemeal rice waffles with sweet coating|Galette de riz complet, avec nappage sucré|Galletta di riso integrale, con copertura dolce|69|636|239|61|2090
14278|Vollkornreiswaffel mit Honig oder Früchten|Wholemeal rice waffles with honey or fruit|Galette de riz complet, au miel ou aux fruits|Galletta di riso integrale, con miele o frutta|69|810|24|66|1610
14280|Rindstatar, zubereitet|Beef tartare, prepared|Tartare de boeuf, préparé|Tartare di manzo, preparato|2|32|52|161|528
14281|Schalotte, roh|Shallot, raw|Echalote, crue|Scalogno, crudo|24|122|3|18|277
14282|Kapern, in Essig eingelegt|Capers, pickled in vinegar|Câpres, au vinaigre|Capperi, sottaceto|41|35|9|22|157
14286|Linzertorte|Linzertorte (Pastry base covered with raspberry sweetmeat)|Tourte de Linz|Torta di Linz|79|523|221|71|1850
14287|Lebkuchen|Lebkuchen|Biscôme|Panpepato|18|687|13|70|1380
14288|Marzipan|Marzipan|Massepain|Marzapane|78|652|185|91|1980
14289|Meringue-Schale|Meringue, shell|Meringue, coque|Meringa, guscio|78|923|0|55|1660
14290|Cordon bleu aus Poulet, gebraten|Cordon bleu from chicken, fried|Cordon bleu de poulet, sauté|Cordon bleu di pollo, saltato in padella|6|102|106|252|1000
14291|Trutenbrust, gepökelt, gekocht, in Scheiben|Turkey breast, cured, cooked, sliced|Poitrine de dinde, salée, cuite, en tranches|Petto di tacchino, salato, cotto, a fette|57|0|17|209|421
14292|Guacamole, hausgemacht|Guacamole, homemade|Guacamole, fait maison|Guacamole, fatto a casa|55|17|129|16|570
14293|Garnele, geschält, gekocht|Shrimp, peeled, cooked|Crevette, décortiquée, cuite|Gambero, sgusciato, cotto|62|0|11|190|363
14294|Nuss-Stängeli|Nut sticks|Bâton aux noisettes|Bastoncini alle nocciole|77|576|192|107|1900
14295|Amaretti (weich)|Amaretti (soft)|Amaretti (moelleux)|Amaretti (morbidi)|77|535|213|124|1940
14296|Laugengebäck trocken (Bretzel, Sticks)|Pretzel sticks (dry lye pretzel)|Bretzel, sticks salés, secs|Salatini tipo sils, secchi (bretzel, sticks)|85|737|43|115|1640
14297|Butter, gesalzen|Butter, salted|Beurre, salé|Burro, salato|9|7|807|7|3010
14298|Maiswaffel, nature|Corn waffle, plain|Galette de maïs, nature|Gallette di mais, naturali|69|835|19|74|1640
14300|Marroni-Püree (für Vermicelles)|Chestnut puree (for vermicelli)|Purée de marrons (pour vermicelles)|Purea di marroni (per vermicelles)|78|470|14|21|926
14301|Edelkastanie, geröstet|Chestnut, roasted|Châtaigne, grillée|Castagna, arrostita|22|411|17|39|885
14302|Schokoladenmousse, hausgemacht|Chocolate mousse, home made|Mousse au chocolat, faite maison|Mousse al cioccolato, fatta in casa|95|231|247|52|1410
14303|Kokosmakrone|Coco macaroon|Macaron à la noix de coco|Dolcetti al cocco|77|574|226|58|1980
14304|Waffelguetzli, gefüllt, mit Schokoladenüberzug|Wafer, filled and coated with chocolate|Gaufrette fourrée et enrobée de chocolat|Cialda ripiena et ricoperta di cioccolato|77|566|305|66|2230"""
)
