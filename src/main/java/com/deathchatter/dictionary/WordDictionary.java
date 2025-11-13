package com.deathchatter.dictionary;

import java.util.*;

/**
 * Comprehensive word dictionary for paranormal communication
 * Contains over 5000 words including causes of death, names, places, and demonic entities
 */
public class WordDictionary {
    
    private List<String> allWords;
    private Random random;
    
    public WordDictionary() {
        this.random = new Random();
        this.allWords = new ArrayList<>();
        initializeDictionary();
    }
    
    /**
     * Initialize the dictionary with all categories of words
     */
    private void initializeDictionary() {
        allWords.addAll(getCausesOfDeath());
        allWords.addAll(getJobTitles());
        allWords.addAll(getNames());
        allWords.addAll(getTownsAndCities());
        allWords.addAll(getCommonWords());
        allWords.addAll(getExpandedEnglishWords());
        allWords.addAll(getDemonicNames());
        allWords.addAll(getDemonicPhrases());
        allWords.addAll(getParanormalTerms());
        allWords.addAll(getEmotionalWords());
        allWords.addAll(getTimeAndDateWords());
        allWords.addAll(getLatinWords());
        
        // Print detailed word count breakdown
        printWordCountBreakdown();
        System.out.println("Dictionary initialized with " + allWords.size() + " total words and phrases");
    }
    
    /**
     * Print a detailed breakdown of word counts by category
     */
    private void printWordCountBreakdown() {
        System.out.println("=== DEATH CHATTER DICTIONARY BREAKDOWN ===");
        System.out.println("Causes of Death: " + getCausesOfDeath().size());
        System.out.println("Job Titles: " + getJobTitles().size());
        System.out.println("Names: " + getNames().size());
        System.out.println("Towns and Cities: " + getTownsAndCities().size());
        System.out.println("Common Words: " + getCommonWords().size());
        System.out.println("Expanded English Words: " + getExpandedEnglishWords().size());
        System.out.println("Demonic Names: " + getDemonicNames().size());
        System.out.println("Demonic Phrases: " + getDemonicPhrases().size());
        System.out.println("Paranormal Terms: " + getParanormalTerms().size());
        System.out.println("Emotional Words: " + getEmotionalWords().size());
        System.out.println("Time and Date Words: " + getTimeAndDateWords().size());
        System.out.println("Latin Words: " + getLatinWords().size());
        
        int totalCount = getCausesOfDeath().size() + getJobTitles().size() + getNames().size() +
                        getTownsAndCities().size() + getCommonWords().size() + getExpandedEnglishWords().size() +
                        getDemonicNames().size() + getDemonicPhrases().size() + getParanormalTerms().size() +
                        getEmotionalWords().size() + getTimeAndDateWords().size() + getLatinWords().size();
        
        System.out.println("==========================================");
        System.out.println("TOTAL CALCULATED: " + totalCount + " words and phrases");
        System.out.println("TARGET: 5000+ words (Progress: " + String.format("%.1f", (totalCount/5000.0)*100) + "%)");
        System.out.println("==========================================");
    }
    
    /**
     * Get a random word from the dictionary
     */
    public String getRandomWord() {
        if (allWords.isEmpty()) {
            return "UNKNOWN";
        }
        return allWords.get(random.nextInt(allWords.size()));
    }
    
    /**
     * Get total number of words in dictionary
     */
    public int getWordCount() {
        return allWords.size();
    }
    
    /**
     * Causes of death - often referenced in paranormal communication
     */
    private List<String> getCausesOfDeath() {
        return Arrays.asList(
            "MURDER", "SUICIDE", "ACCIDENT", "DROWNING", "FIRE", "POISON", "STABBING", "SHOOTING",
            "HANGING", "SUFFOCATION", "STRANGULATION", "HEART ATTACK", "STROKE", "CANCER", "DISEASE",
            "PLAGUE", "FEVER", "PNEUMONIA", "TUBERCULOSIS", "INFLUENZA", "CHOLERA", "SMALLPOX",
            "FALLING", "CRUSHED", "EXPLOSION", "ELECTROCUTION", "HYPOTHERMIA", "HEATSTROKE",
            "BLEEDING", "INFECTION", "OVERDOSE", "ALLERGIC REACTION", "ASPHYXIATION", "CARDIAC ARREST",
            "ANEURYSM", "EMBOLISM", "SEIZURE", "DIABETIC COMA", "KIDNEY FAILURE", "LIVER FAILURE",
            "RESPIRATORY FAILURE", "SEPSIS", "SHOCK", "TRAUMA", "BURNS", "FROSTBITE", "DEHYDRATION",
            "STARVATION", "EXHAUSTION", "OLD AGE", "NATURAL CAUSES", "UNKNOWN CAUSE", "SUDDEN DEATH",
            "VIOLENT DEATH", "PEACEFUL DEATH", "TRAGIC ACCIDENT", "WORK ACCIDENT", "CAR ACCIDENT",
            "PLANE CRASH", "TRAIN CRASH", "BOAT ACCIDENT", "INDUSTRIAL ACCIDENT", "MINING ACCIDENT",
            "CONSTRUCTION ACCIDENT", "MEDICAL ERROR", "SURGICAL COMPLICATIONS", "ANESTHESIA COMPLICATION",
            "CHILDBIRTH COMPLICATIONS", "PREGNANCY COMPLICATIONS", "MISCARRIAGE", "STILLBIRTH",
            "INFANT DEATH", "CHILDHOOD DEATH", "ADOLESCENT DEATH", "PREMATURE DEATH", "UNTIMELY DEATH"
        );
    }
    
    /**
     * Historical and modern job titles
     */
    private List<String> getJobTitles() {
        return Arrays.asList(
            "DOCTOR", "NURSE", "TEACHER", "LAWYER", "POLICE OFFICER", "FIREFIGHTER", "SOLDIER",
            "FARMER", "BLACKSMITH", "CARPENTER", "MASON", "BAKER", "BUTCHER", "TAILOR", "SHOEMAKER",
            "MERCHANT", "BANKER", "CLERK", "SECRETARY", "ACCOUNTANT", "ENGINEER", "ARCHITECT",
            "PRIEST", "MINISTER", "NUN", "MONK", "BISHOP", "CARDINAL", "POPE", "RABBI", "IMAM",
            "JUDGE", "MAGISTRATE", "SHERIFF", "MARSHAL", "DETECTIVE", "INVESTIGATOR", "CORONER",
            "UNDERTAKER", "GRAVEDIGGER", "MORTICIAN", "EMBALMER", "PATHOLOGIST", "SURGEON",
            "MIDWIFE", "PHARMACIST", "DENTIST", "VETERINARIAN", "PILOT", "CAPTAIN", "SAILOR",
            "FISHERMAN", "HUNTER", "TRAPPER", "MINER", "LUMBERJACK", "FACTORY WORKER", "MACHINIST",
            "ELECTRICIAN", "PLUMBER", "PAINTER", "ROOFER", "GARDENER", "COOK", "CHEF", "WAITER",
            "WAITRESS", "BARTENDER", "INNKEEPER", "STABLE HAND", "COACHMAN", "BLACKSMITH",
            "WHEELWRIGHT", "COOPER", "TANNER", "WEAVER", "SPINNER", "SEAMSTRESS", "LAUNDRESS",
            "SERVANT", "MAID", "BUTLER", "VALET", "GOVERNESS", "TUTOR", "LIBRARIAN", "SCHOLAR",
            "SCIENTIST", "INVENTOR", "ARTIST", "MUSICIAN", "ACTOR", "WRITER", "JOURNALIST",
            "PHOTOGRAPHER", "CIRCUS PERFORMER", "ACROBAT", "MAGICIAN", "FORTUNE TELLER", "MEDIUM"
        );
    }
    
    /**
     * Common first and last names from different eras
     */
    private List<String> getNames() {
        return Arrays.asList(
            // Victorian Era Names
            "ALBERT", "ARTHUR", "CHARLES", "EDWARD", "FREDERICK", "GEORGE", "HENRY", "JAMES",
            "JOHN", "JOSEPH", "RICHARD", "ROBERT", "THOMAS", "WALTER", "WILLIAM",
            "ALICE", "ANNIE", "CATHERINE", "CHARLOTTE", "ELIZABETH", "EMILY", "FLORENCE",
            "GRACE", "HELEN", "MARGARET", "MARY", "SARAH", "VICTORIA", "VIOLET",
            
            // Common Surnames
            "ADAMS", "BAKER", "CLARK", "DAVIS", "EVANS", "FISHER", "GARCIA", "HARRIS",
            "JACKSON", "JOHNSON", "JONES", "KELLY", "LEWIS", "MARTIN", "MILLER", "MOORE",
            "NELSON", "PARKER", "ROBERTS", "SMITH", "TAYLOR", "THOMAS", "THOMPSON", "WHITE",
            "WILLIAMS", "WILSON", "WRIGHT", "YOUNG", "ANDERSON", "BROWN", "CAMPBELL",
            "CARTER", "COLLINS", "COOPER", "COX", "EDWARDS", "GONZALEZ", "GREEN", "HALL",
            "HERNANDEZ", "HILL", "KING", "LEE", "LOPEZ", "MITCHELL", "PEREZ", "PHILLIPS",
            "RODRIGUEZ", "SCOTT", "TURNER", "WALKER", "WARD", "WATSON", "WOOD",
            
            // International Names
            "ALESSANDRO", "ANTONIO", "FRANCISCO", "GIOVANNI", "GIUSEPPE", "MARIA", "PIETRO",
            "ANDRE", "FRANCOIS", "JEAN", "LOUIS", "MARIE", "MICHEL", "PIERRE",
            "ALEXANDER", "DMITRI", "IVAN", "MIKHAIL", "NIKOLAI", "OLGA", "SVETLANA",
            "AKIRA", "HIROSHI", "KENJI", "SAKURA", "TAKESHI", "YUKI"
        );
    }
    
    /**
     * Towns, cities, and geographical locations - English focus
     */
    private List<String> getTownsAndCities() {
        return Arrays.asList(
            // Major English Cities
            "LONDON", "MANCHESTER", "BIRMINGHAM", "LEEDS", "GLASGOW", "SHEFFIELD",
            "BRISTOL", "EDINBURGH", "LEICESTER", "LIVERPOOL", "COVENTRY", "CARDIFF",
            "BRADFORD", "BELFAST", "NOTTINGHAM", "PLYMOUTH", "STOKE ON TRENT",
            "WOLVERHAMPTON", "DERBY", "SWANSEA", "SOUTHAMPTON", "SALFORD",
            "ABERDEEN", "WESTMINSTER", "READING", "LUTON", "YORK", "STOCKPORT",
            "SUNDERLAND", "DUDLEY", "HULL", "MILTON KEYNES", "PRESTON", "NEWPORT",
            "SWINDON", "SOUTHEND ON SEA", "BOLTON", "BOURNEMOUTH", "PETERBOROUGH",
            "CAMBRIDGE", "DONCASTER", "IPSWICH", "TELFORD", "WATFORD", "EXETER",
            "BLACKPOOL", "SLOUGH", "GLOUCESTER", "CRAWLEY", "MIDDLESBROUGH",
            "OXFORD", "BLACKBURN", "COLCHESTER", "OLDHAM", "ST HELENS", "WOKING",
            
            // Historic English Towns
            "CANTERBURY", "WINCHESTER", "BATH", "CHESTER", "WARWICK", "STRATFORD UPON AVON",
            "HASTINGS", "RYE", "WHITBY", "YORK", "LINCOLN", "DURHAM", "WELLS",
            "GLASTONBURY", "TINTAGEL", "STONEHENGE", "AVEBURY", "SALISBURY",
            "CHICHESTER", "ROCHESTER", "ST ALBANS", "COLCHESTER", "EXETER",
            "WORCESTER", "HEREFORD", "SHREWSBURY", "LUDLOW", "CONWAY", "CAERNARFON",
            
            // Notable English Villages and Hamlets
            "CHIPPING CAMPDEN", "BOURTON ON THE WATER", "CASTLE COMBE", "LACOCK",
            "CLOVELLY", "POLPERRO", "ST IVES", "MOUSEHOLE", "FOWEY", "PADSTOW",
            "ROBIN HOODS BAY", "STAITHES", "BAMBURGH", "ALNWICK", "CORFE CASTLE",
            "CHIPPING NORTON", "BURFORD", "STOW ON THE WOLD", "BROADWAY",
            "WINCHCOMBE", "TETBURY", "MALMESBURY", "BRADFORD ON AVON", "FROME",
            "GLASTONBURY", "WELLS", "CHEDDAR", "WESTON SUPER MARE", "BURNHAM ON SEA",
            
            // Haunted English Locations
            "BORLEY", "PLUCKLEY", "PENDLE HILL", "BERRY POMEROY", "HIGHGATE",
            "GREYFRIARS KIRKYARD", "ANCIENT RAM INN", "TOWER OF LONDON",
            "HAMPTON COURT", "BLICKLING HALL", "RAYNHAM HALL", "SAMLESBURY HALL",
            "CHILLINGHAM CASTLE", "GLAMIS CASTLE", "LEAP CASTLE", "WARWICK CASTLE",
            "BERKELEY CASTLE", "LUDLOW CASTLE", "KENILWORTH CASTLE", "BODIAM CASTLE",
            
            // English Counties
            "YORKSHIRE", "LANCASHIRE", "DEVON", "CORNWALL", "DORSET", "SOMERSET",
            "KENT", "SUSSEX", "SURREY", "HAMPSHIRE", "BERKSHIRE", "OXFORDSHIRE",
            "BUCKINGHAMSHIRE", "HERTFORDSHIRE", "ESSEX", "SUFFOLK", "NORFOLK",
            "CAMBRIDGESHIRE", "BEDFORDSHIRE", "NORTHAMPTONSHIRE", "WARWICKSHIRE",
            "WORCESTERSHIRE", "HEREFORDSHIRE", "GLOUCESTERSHIRE", "WILTSHIRE",
            "STAFFORDSHIRE", "SHROPSHIRE", "CHESHIRE", "DERBYSHIRE", "NOTTINGHAMSHIRE",
            "LEICESTERSHIRE", "LINCOLNSHIRE", "RUTLAND", "NORTHUMBERLAND",
            "CUMBRIA", "DURHAM", "TYNE AND WEAR", "CLEVELAND", "NORTH YORKSHIRE",
            "WEST YORKSHIRE", "SOUTH YORKSHIRE", "HUMBERSIDE", "GREATER MANCHESTER",
            "MERSEYSIDE", "CHESHIRE", "CLWYD", "DYFED", "GWENT", "GWYNEDD",
            "MID GLAMORGAN", "POWYS", "SOUTH GLAMORGAN", "WEST GLAMORGAN",
            
            // Scottish Places
            "HIGHLANDS", "LOWLANDS", "HEBRIDES", "ORKNEY", "SHETLAND", "SKYE",
            "MULL", "IONA", "ISLAY", "ARRAN", "BUTE", "STIRLING", "PERTH",
            "INVERNESS", "FORT WILLIAM", "OBAN", "DUNDEE", "ST ANDREWS",
            "PEEBLES", "MELROSE", "JEDBURGH", "HAWICK", "GALASHIELS", "SELKIRK",
            
            // Welsh Places
            "SNOWDONIA", "ANGLESEY", "PEMBROKESHIRE", "GOWER", "BRECON BEACONS",
            "CONWY", "BANGOR", "LLANDUDNO", "RHYL", "WREXHAM", "MOLD", "FLINT",
            "ABERYSTWYTH", "CARMARTHEN", "LLANELLI", "NEATH", "PORT TALBOT",
            "BRIDGEND", "MERTHYR TYDFIL", "PONTYPRIDD", "CAERPHILLY", "MONMOUTH",
            
            // Northern Ireland Places
            "ANTRIM", "ARMAGH", "DOWN", "FERMANAGH", "LONDONDERRY", "TYRONE",
            "BALLYMENA", "BANGOR", "CARRICKFERGUS", "COLERAINE", "CRAIGAVON",
            "LISBURN", "NEWRY", "NEWTOWNABBEY", "OMAGH", "ENNISKILLEN",
            
            // Newcastle upon Tyne Area Towns and Villages
            "NEWCASTLE UPON TYNE", "GATESHEAD", "GOSFORTH", "JESMOND", "HEATON",
            "WALKER", "BYKER", "ELSWICK", "BENWELL", "FENHAM", "DENTON", "LEMINGTON",
            "NEWBURN", "THROCKLEY", "WALBOTTLE", "CHAPEL HOUSE", "COWGATE",
            "FAWDON", "KENTON", "KINGSBURY", "NORTH GOSFORTH", "SOUTH GOSFORTH",
            "WESTERHOPE", "WOOLSINGTON", "CRAMLINGTON", "BLYTH", "ASHINGTON",
            "MORPETH", "HEXHAM", "PONTELAND", "PRUDHOE", "RYTON", "BLAYDON",
            "WHICKHAM", "DUNSTON", "FELLING", "PELAW", "HEBBURN", "JARROW",
            "SOUTH SHIELDS", "NORTH SHIELDS", "TYNEMOUTH", "CULLERCOATS",
            "WHITLEY BAY", "MONKSEATON", "BENTON", "LONGBENTON", "KILLINGWORTH",
            "FOREST HALL", "WALLSEND", "WILLINGTON QUAY", "HOWDON", "HOLY ISLAND",
            "BERWICK UPON TWEED", "ALNMOUTH", "WARKWORTH", "AMBLE", "ROTHBURY",
            "BELLINGHAM", "HALTWHISTLE", "HAYDON BRIDGE", "CORBRIDGE", "OVINGHAM",
            "STOCKSFIELD", "RIDING MILL", "MATFEN", "STAMFORDHAM", "KIRKWHELPINGTON",
            "OTTERBURN", "ELSDON", "HARBOTTLE", "HOLYSTONE", "ALWINTON",
            
            // Sunderland Area Towns and Villages
            "SUNDERLAND", "WASHINGTON", "HOUGHTON LE SPRING", "HETTON LE HOLE",
            "SEAHAM", "PETERLEE", "EASINGTON", "MURTON", "DALTON LE DALE",
            "COLD HESLEDON", "SHOTTON COLLIERY", "WINGATE", "CASTLE EDEN",
            "THORNLEY", "WHEATLEY HILL", "TRIMDON", "SEDGEFIELD", "FISHBURN",
            "CORNFORTH", "COXHOE", "BOWBURN", "KELLOE", "CASSOP", "QUARRINGTON HILL",
            "WEST RAINTON", "EAST RAINTON", "FENCE HOUSES", "PENSHAW", "BOURNMOOR",
            "SHINEY ROW", "LAMBTON", "NEWBOTTLE", "PHILADELPHIA", "FATFIELD",
            "OXCLOSE", "RICKLETON", "HARRATON", "BARLEY MOW", "SPRINGWELL",
            "USWORTH", "NISSAN", "CONCORD", "BARMSTON", "RYHOPE", "TUNSTALL",
            "SILKSWORTH", "DOXFORD", "BURDON", "CLEADON", "WHITBURN", "MARSDEN",
            "SOUTH BENTS", "SEABURN", "ROKER", "FULWELL", "MONKWEARMOUTH",
            "SOUTHWICK", "PALLION", "MILLFIELD", "FORD", "PENNYWELL", "GRINDON",
            "THORNEY CLOSE", "BARNES", "REDHOUSE", "HYLTON", "CASTLETOWN",
            "DOWNHILL", "CARLEY HILL", "HUMBLEDON", "FARRINGDON", "EAST HERRINGTON",
            "MIDDLE HERRINGTON", "WEST HERRINGTON", "OFFERTON", "HASTINGS HILL",
            
            // International Cities (for diversity)
            "PARIS", "BERLIN", "ROME", "MADRID", "AMSTERDAM", "VIENNA", "PRAGUE",
            "BUDAPEST", "WARSAW", "STOCKHOLM", "COPENHAGEN", "OSLO", "HELSINKI", "DUBLIN",
            "ATHENS", "ISTANBUL", "MOSCOW", "ST PETERSBURG", "ZURICH", "GENEVA",
            "BRUSSELS", "LUXEMBOURG", "LISBON", "BARCELONA", "MILAN", "NAPLES",
            "FLORENCE", "VENICE", "BOLOGNA", "TURIN"
        );
    }
    
    /**
     * Common English dictionary words
     */
    private List<String> getCommonWords() {
        return Arrays.asList(
            "HELP", "PAIN", "COLD", "DARK", "LIGHT", "SHADOW", "WHISPER", "ECHO", "VOICE",
            "CALL", "CRY", "SCREAM", "SILENCE", "QUIET", "LOUD", "NOISE", "SOUND", "MUSIC",
            "SONG", "PRAYER", "BLESSING", "CURSE", "SPELL", "MAGIC", "POWER", "FORCE",
            "ENERGY", "SPIRIT", "SOUL", "HEART", "MIND", "BODY", "FLESH", "BONE", "BLOOD",
            "TEAR", "SWEAT", "BREATH", "LIFE", "DEATH", "BIRTH", "REBIRTH", "RESURRECTION",
            "HEAVEN", "HELL", "PURGATORY", "LIMBO", "PARADISE", "UNDERWORLD", "AFTERLIFE",
            "ETERNITY", "INFINITY", "TIME", "SPACE", "DIMENSION", "REALM", "PLANE", "WORLD",
            "EARTH", "SKY", "GROUND", "WATER", "FIRE", "AIR", "WIND", "STORM", "RAIN",
            "SNOW", "ICE", "HEAT", "WARMTH", "COMFORT", "PEACE", "WAR", "BATTLE", "FIGHT",
            "STRUGGLE", "CONFLICT", "VICTORY", "DEFEAT", "SUCCESS", "FAILURE", "HOPE",
            "FEAR", "LOVE", "HATE", "ANGER", "JOY", "SADNESS", "HAPPINESS", "SORROW",
            "GRIEF", "MOURNING", "CELEBRATION", "PARTY", "WEDDING", "FUNERAL", "BURIAL",
            "GRAVE", "CEMETERY", "TOMB", "COFFIN", "CASKET", "MAUSOLEUM", "CRYPT", "VAULT",
            "CHURCH", "CHAPEL", "CATHEDRAL", "TEMPLE", "MOSQUE", "SYNAGOGUE", "MONASTERY",
            "CONVENT", "ABBEY", "SHRINE", "ALTAR", "CROSS", "CRUCIFIX", "BIBLE", "QURAN",
            "TORAH", "PSALM", "HYMN", "SERMON", "MASS", "SERVICE", "RITUAL", "CEREMONY",
            "SACRAMENT", "BAPTISM", "COMMUNION", "CONFIRMATION", "MARRIAGE", "ORDINATION",
            "LAST RITES", "FUNERAL RITES", "MEMORIAL", "REMEMBRANCE", "MEMORY", "DREAM",
            "NIGHTMARE", "VISION", "HALLUCINATION", "APPARITION", "GHOST", "PHANTOM",
            "SPECTER", "WRAITH", "BANSHEE", "POLTERGEIST", "MANIFESTATION", "PRESENCE"
        );
    }
    
    /**
     * Demonic names from various mythologies and demonology
     */
    private List<String> getDemonicNames() {
        return Arrays.asList(
            // Major Demons from Christian Demonology
            "LUCIFER", "SATAN", "BEELZEBUB", "ASMODEUS", "BELIAL", "MAMMON", "LEVIATHAN",
            "BELPHEGOR", "ASTAROTH", "BAAL", "MOLOCH", "ABADDON", "APOLLYON", "AZAZEL",
            "LILITH", "MEPHISTOPHELES", "BAPHOMET", "DAGON", "BEHEMOTH", "SAMAEL",
            
            // Lesser Known Demons
            "AGARES", "VASSAGO", "GAMIGINA", "MARBAS", "VALEFOR", "AMON", "BARBATOS",
            "PAIMON", "BUER", "GUSION", "SITRI", "BELETH", "LERAJE", "ELIGOS", "ZEPAR",
            "BOTIS", "BATHIN", "SALLOS", "PURSON", "MARAX", "IPOS", "AIM", "NABERIUS",
            "GLASYA", "BUNE", "RONOVE", "BERITH", "ASTAROTH", "FORNEUS", "FORAS",
            "ASMODAY", "GAAP", "FURFUR", "MARCHOSIAS", "STOLAS", "PHENEX", "HALPHAS",
            "MALPHAS", "RAUM", "FOCALOR", "VEPAR", "SABNOCK", "SHAX", "VINE", "BIFRONS",
            "VUAL", "HAAGENTI", "CROCELL", "FURCAS", "BALAM", "ALLOCES", "CAIM",
            "MURMUR", "OROBAS", "GREMORY", "OSE", "AMY", "ORIAS", "VAPULA", "ZAGAN",
            "VALAC", "ANDRAS", "FLAUROS", "ANDREALPHUS", "KIMARIS", "AMDUSIAS",
            "BELIAL", "DECARABIA", "SEERE", "DANTALION", "ANDROMALIUS",
            
            // From Other Mythologies
            "MORRIGAN", "BANSHEE", "DULLAHAN", "SLUAGH", "CHANGELING", "REDCAP",
            "NUCKELAVEE", "KELPIE", "SELKIE", "BEAN SIDHE", "FETCH", "WRAITH",
            "REVENANT", "DRAUGR", "LICH", "VAMPIRE", "NOSFERATU", "SUCCUBUS", "INCUBUS",
            "MARE", "NIGHTMARE", "SHADOW PERSON", "HAT MAN", "BLACK EYED CHILD",
            
            // International Demons
            "ONI", "YOKAI", "TENGU", "KITSUNE", "RAKSASA", "ASURA", "PISACHA", "VETALA",
            "CHUREL", "DJINN", "IFRIT", "MARID", "GHUL", "WENDIGO", "SKINWALKER",
            "THUNDERBIRD", "CHUPACABRA", "MOTHMAN", "JERSEY DEVIL", "BIGFOOT", "SASQUATCH"
        );
    }
    
    /**
     * Demonic and occult phrases
     */
    private List<String> getDemonicPhrases() {
        return Arrays.asList(
            // Latin Phrases (Often Used in Occult)
            "INFERNUM", "DIABOLI", "MALEFICUS", "MALEDICTUS", "DAMNATUS", "PERDITUS",
            "TENEBRARUM", "MORTIS", "SANGUIS", "CRUOR", "DOLOR", "POENA", "TORMENTUM",
            "GEHENNA", "TARTARUS", "ABYSS", "CHASM", "VOID", "DARKNESS", "SHADOW",
            "EVIL", "WICKEDNESS", "SIN", "CORRUPTION", "DECAY", "ROT", "PESTILENCE",
            "PLAGUE", "CURSE", "HEX", "JINX", "SPELL", "ENCHANTMENT", "SORCERY",
            "WITCHCRAFT", "BLACK MAGIC", "DARK ARTS", "NECROMANCY", "DIVINATION",
            "SUMMONING", "INVOCATION", "CONJURATION", "BINDING", "BANISHMENT",
            "EXORCISM", "PURIFICATION", "CLEANSING", "PROTECTION", "WARD", "SEAL",
            
            // Threatening/Warning Phrases
            "GET OUT", "LEAVE NOW", "GO AWAY", "NOT WELCOME", "MINE", "STAY AWAY",
            "DANGER", "WARNING", "BEWARE", "TURN BACK", "NO ESCAPE", "TRAPPED",
            "LOST", "FORGOTTEN", "ABANDONED", "ALONE", "ISOLATED", "CONDEMNED",
            "DOOMED", "CURSED", "HAUNTED", "POSSESSED", "INFECTED", "CORRUPTED",
            "TAINTED", "DEFILED", "DESECRATED", "VIOLATED", "BROKEN", "SHATTERED",
            "DESTROYED", "RUINED", "DEVASTATED", "ANNIHILATED", "OBLITERATED",
            
            // Emotional States
            "TORMENTED", "ANGUISHED", "SUFFERING", "AGONY", "MISERY", "DESPAIR",
            "HOPELESS", "HELPLESS", "POWERLESS", "WEAK", "VULNERABLE", "EXPOSED",
            "NAKED", "DEFENSELESS", "UNPROTECTED", "UNSAFE", "THREATENED", "MENACED",
            "STALKED", "HUNTED", "PURSUED", "CHASED", "FOLLOWED", "WATCHED", "OBSERVED",
            "MONITORED", "SCRUTINIZED", "EXAMINED", "STUDIED", "ANALYZED", "DISSECTED",
            
            // Time and Urgency
            "NOW", "IMMEDIATELY", "QUICKLY", "HURRY", "RUSH", "URGENT", "EMERGENCY",
            "CRISIS", "DISASTER", "CATASTROPHE", "APOCALYPSE", "END TIMES", "JUDGMENT",
            "RECKONING", "RETRIBUTION", "VENGEANCE", "REVENGE", "PUNISHMENT", "JUSTICE",
            "CONSEQUENCES", "PRICE", "COST", "PAYMENT", "DEBT", "OBLIGATION", "DUTY",
            "RESPONSIBILITY", "BURDEN", "WEIGHT", "PRESSURE", "STRESS", "STRAIN",
            "TENSION", "ANXIETY", "WORRY", "CONCERN", "FEAR", "TERROR", "HORROR",
            "DREAD", "PANIC", "HYSTERIA", "MADNESS", "INSANITY", "LUNACY", "DELIRIUM"
        );
    }
    
    /**
     * Paranormal investigation terms
     */
    private List<String> getParanormalTerms() {
        return Arrays.asList(
            "APPARITION", "MANIFESTATION", "MATERIALIZATION", "ECTOPLASM", "ORBS",
            "MIST", "FOG", "VAPOR", "ENERGY", "AURA", "ELECTROMAGNETIC", "EMF",
            "TEMPERATURE", "COLD SPOT", "HOT SPOT", "ANOMALY", "DISTURBANCE",
            "INTERFERENCE", "STATIC", "WHITE NOISE", "EVP", "VOICE", "WHISPER",
            "FOOTSTEPS", "KNOCKING", "RAPPING", "TAPPING", "SCRATCHING", "DRAGGING",
            "MOVING", "SHIFTING", "FLOATING", "LEVITATION", "TELEKINESIS",
            "PSYCHOKINESIS", "POLTERGEIST", "INTELLIGENT", "RESIDUAL", "PORTAL",
            "VORTEX", "GATEWAY", "THRESHOLD", "BOUNDARY", "BARRIER", "VEIL",
            "DIMENSION", "PLANE", "REALM", "LAYER", "FREQUENCY", "VIBRATION",
            "RESONANCE", "HARMONIC", "OSCILLATION", "WAVELENGTH", "AMPLITUDE",
            "INTENSITY", "MAGNITUDE", "FORCE", "POWER", "STRENGTH", "WEAKNESS",
            "VULNERABILITY", "SENSITIVITY", "RECEPTIVITY", "OPENNESS", "AWARENESS",
            "CONSCIOUSNESS", "SUBCONSCIOUS", "UNCONSCIOUS", "PSYCHE", "MIND",
            "TELEPATHY", "CLAIRVOYANCE", "CLAIRAUDIENCE", "CLAIRSENTIENCE",
            "PRECOGNITION", "POSTCOGNITION", "REMOTE VIEWING", "ASTRAL PROJECTION",
            "OUT OF BODY", "NEAR DEATH", "LIMINAL", "THRESHOLD", "CROSSING OVER",
            "PASSING", "TRANSITION", "TRANSFORMATION", "METAMORPHOSIS", "CHANGE"
        );
    }
    
    /**
     * Emotional words often associated with spirits
     */
    private List<String> getEmotionalWords() {
        return Arrays.asList(
            "LONELY", "LOST", "CONFUSED", "SCARED", "FRIGHTENED", "TERRIFIED",
            "ANGRY", "FURIOUS", "ENRAGED", "HOSTILE", "AGGRESSIVE", "VIOLENT",
            "PEACEFUL", "CALM", "SERENE", "TRANQUIL", "CONTENT", "HAPPY",
            "JOYFUL", "ELATED", "ECSTATIC", "BLISSFUL", "EUPHORIC", "EXCITED",
            "ENTHUSIASTIC", "EAGER", "ANXIOUS", "NERVOUS", "WORRIED", "CONCERNED",
            "TROUBLED", "DISTURBED", "UPSET", "DISTRESSED", "DEVASTATED",
            "HEARTBROKEN", "CRUSHED", "SHATTERED", "BROKEN", "DAMAGED",
            "HURT", "WOUNDED", "INJURED", "HARMED", "SUFFERING", "PAIN",
            "ACHING", "THROBBING", "BURNING", "STINGING", "SHARP", "DULL",
            "CHRONIC", "CONSTANT", "PERSISTENT", "RELENTLESS", "UNENDING",
            "ETERNAL", "INFINITE", "BOUNDLESS", "LIMITLESS", "ENDLESS",
            "FOREVER", "ALWAYS", "NEVER", "SOMETIMES", "RARELY", "OFTEN",
            "FREQUENTLY", "CONSTANTLY", "CONTINUOUSLY", "REPEATEDLY",
            "AGAIN", "ONCE MORE", "RETURN", "COMEBACK", "REVIVAL", "RENEWAL",
            "RESTORATION", "RECOVERY", "HEALING", "MENDING", "FIXING",
            "REPAIRING", "REBUILDING", "RECONSTRUCTING", "RECREATING"
        );
    }
    
    /**
     * Time and date related words
     */
    private List<String> getTimeAndDateWords() {
        return Arrays.asList(
            // Times
            "MIDNIGHT", "DAWN", "SUNRISE", "MORNING", "NOON", "AFTERNOON",
            "SUNSET", "DUSK", "EVENING", "NIGHT", "WITCHING HOUR", "THREE AM",
            "DEADLINE", "APPOINTMENT", "MEETING", "DATE", "TIME",
            
            // Days
            "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY",
            "YESTERDAY", "TODAY", "TOMORROW", "WEEKEND", "WEEKDAY",
            
            // Months
            "JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE",
            "JULY", "AUGUST", "SEPTEMBER", "OCTOBER", "NOVEMBER", "DECEMBER",
            
            // Seasons
            "SPRING", "SUMMER", "AUTUMN", "FALL", "WINTER",
            
            // Years and Eras
            "EIGHTEEN HUNDREDS", "NINETEEN HUNDREDS", "VICTORIAN", "EDWARDIAN",
            "MEDIEVAL", "RENAISSANCE", "INDUSTRIAL", "MODERN", "CONTEMPORARY",
            "ANCIENT", "PREHISTORIC", "PRIMORDIAL", "BEGINNING", "GENESIS",
            "ORIGIN", "START", "COMMENCEMENT", "INITIATION", "INCEPTION",
            "BIRTH", "CREATION", "FORMATION", "ESTABLISHMENT", "FOUNDATION",
            "END", "CONCLUSION", "TERMINATION", "FINISH", "COMPLETION",
            "FINALE", "CLIMAX", "CULMINATION", "RESOLUTION", "CLOSURE"
        );
    }
    
    /**
     * Expanded English dictionary words to reach 5000+ total words
     */
    private List<String> getExpandedEnglishWords() {
        return Arrays.asList(
            // Common English Nouns (A-C)
            "ABILITY", "ABSENCE", "ACCIDENT", "ACCOUNT", "ACTION", "ACTIVITY", "ADDRESS", "ADVANTAGE",
            "ADVENTURE", "ADVICE", "AFFAIR", "AFTERNOON", "AGE", "AGENCY", "AGENT", "AGREEMENT",
            "AIR", "ALARM", "AMOUNT", "ANIMAL", "ANSWER", "ANXIETY", "APARTMENT", "APPEARANCE",
            "APPLICATION", "APPOINTMENT", "AREA", "ARGUMENT", "ARM", "ARMY", "ARRANGEMENT", "ARRIVAL",
            "ART", "ARTICLE", "ARTIST", "ATMOSPHERE", "ATTACK", "ATTEMPT", "ATTENTION", "ATTITUDE",
            "AUDIENCE", "AUTHOR", "AUTHORITY", "BABY", "BACK", "BACKGROUND", "BAG", "BALANCE",
            "BALL", "BAND", "BANK", "BASE", "BATTLE", "BEACH", "BEAUTY", "BED", "BEGINNING",
            "BEHAVIOR", "BENEFIT", "BICYCLE", "BILL", "BIRD", "BIRTH", "BIRTHDAY", "BLOCK",
            "BLOOD", "BOARD", "BOAT", "BOOK", "BOTTLE", "BOTTOM", "BOX", "BOY", "BRAIN",
            "BRANCH", "BREAD", "BREAKFAST", "BREATH", "BRIDGE", "BROTHER", "BUILDING", "BUSINESS",
            "BUTTON", "CAKE", "CAMERA", "CAMP", "CAMPAIGN", "CANCER", "CANDIDATE", "CAPITAL",
            "CAR", "CARD", "CARE", "CAREER", "CASE", "CASH", "CAT", "CAUSE", "CELL",
            "CENTER", "CENTURY", "CEREMONY", "CHAIN", "CHAIR", "CHALLENGE", "CHAMPION", "CHANCE",
            "CHANGE", "CHAPTER", "CHARACTER", "CHARGE", "CHARITY", "CHART", "CHEMICAL", "CHEST",
            "CHILD", "CHILDHOOD", "CHOICE", "CHURCH", "CIRCLE", "CITIZEN", "CITY", "CLASS",
            "CLIMATE", "CLOCK", "CLOTHES", "CLOUD", "CLUB", "COACH", "COAST", "COAT",
            "CODE", "COFFEE", "COLLECTION", "COLLEGE", "COLOR", "COMBINATION", "COMMITTEE", "COMMON",
            "COMMUNITY", "COMPANY", "COMPARISON", "COMPETITION", "COMPLAINT", "COMPUTER", "CONCEPT", "CONCERN",
            "CONDITION", "CONFERENCE", "CONFIDENCE", "CONNECTION", "CONSEQUENCE", "CONSIDERATION", "CONSUMER", "CONTACT",
            "CONTEST", "CONTEXT", "CONTRACT", "CONTROL", "CONVERSATION", "COPY", "CORNER", "COST",
            "COUNTRY", "COUNTY", "COUPLE", "COURAGE", "COURSE", "COURT", "COUSIN", "COVER",
            "CREAM", "CREDIT", "CREW", "CRIME", "CRISIS", "CRITICISM", "CULTURE", "CUSTOMER",
            
            // Common English Nouns (D-H)
            "DAMAGE", "DANCE", "DANGER", "DATA", "DATABASE", "DAUGHTER", "DAY", "DEAD",
            "DEAL", "DEALER", "DEBATE", "DEBT", "DECISION", "DEFINITION", "DEGREE", "DELIVERY",
            "DEMAND", "DEPARTMENT", "DEPRESSION", "DEPTH", "DESIGN", "DESIGNER", "DESIRE", "DESK",
            "DETAIL", "DEVELOPMENT", "DEVICE", "DIAMOND", "DIARY", "DIFFERENCE", "DIFFICULTY", "DINNER",
            "DIRECTION", "DIRECTOR", "DISCOUNT", "DISCUSSION", "DISEASE", "DISK", "DISTANCE", "DISTRIBUTION",
            "DOCTOR", "DOCUMENT", "DOG", "DOOR", "DOUBT", "DRAFT", "DRAMA", "DRAWER",
            "DRAWING", "DRESS", "DRINK", "DRIVE", "DRIVER", "DROP", "DRUG", "DUST",
            "DUTY", "EARTH", "ECONOMICS", "ECONOMY", "EDUCATION", "EFFECT", "EFFORT", "EGG",
            "ELECTION", "EMERGENCY", "EMOTION", "EMPHASIS", "EMPLOYEE", "EMPLOYER", "EMPLOYMENT", "ENGINE",
            "ENGINEER", "ENTERTAINMENT", "ENTHUSIASM", "ENVIRONMENT", "EPISODE", "EQUIPMENT", "ERROR", "ESTABLISHMENT",
            "ESTATE", "ESTIMATE", "EVENING", "EVENT", "EVIDENCE", "EXAMPLE", "EXCHANGE", "EXCITEMENT",
            "EXERCISE", "EXISTENCE", "EXIT", "EXPERIENCE", "EXPERIMENT", "EXPERT", "EXPLANATION", "EXPRESSION",
            "EXTENSION", "EYE", "FACE", "FACT", "FACTORY", "FAILURE", "FAMILY", "FAN",
            "FARM", "FARMER", "FASHION", "FATHER", "FEATURE", "FEEDBACK", "FEELING", "FEMALE",
            "FIELD", "FIGHT", "FIGURE", "FILE", "FILM", "FINGER", "FISH", "FLIGHT",
            "FLOOR", "FLOWER", "FOCUS", "FOOD", "FOOT", "FOOTBALL", "FORCE", "FOREST",
            "FORM", "FORMAT", "FORTUNE", "FOUNDATION", "FRAME", "FREEDOM", "FRIEND", "FRUIT",
            "FUEL", "FUNCTION", "FUND", "FUTURE", "GAIN", "GAME", "GARDEN", "GAS",
            "GATE", "GENERATION", "GIFT", "GIRL", "GLASS", "GOAL", "GOLD", "GOVERNMENT",
            "GRADE", "GRANDFATHER", "GRANDMOTHER", "GRASS", "GROUND", "GROUP", "GROWTH", "GUARD",
            "GUEST", "GUIDE", "GUN", "HAIR", "HALF", "HALL", "HAND", "HANDLE",
            "HEAD", "HEALTH", "HEARING", "HEART", "HEAT", "HEIGHT", "HELP", "HERO",
            "HIGHLIGHT", "HIGHWAY", "HISTORY", "HOLIDAY", "HOME", "HOMEWORK", "HONEY", "HOPE",
            "HORSE", "HOSPITAL", "HOTEL", "HOUR", "HOUSE", "HOUSING", "HUMAN", "HUSBAND",
            
            // Common English Nouns (I-P)
            "ICE", "IDEA", "IMAGE", "IMAGINATION", "IMPACT", "IMPORTANCE", "IMPRESSION", "IMPROVEMENT",
            "INCOME", "INCREASE", "INDEPENDENCE", "INDIVIDUAL", "INDUSTRY", "INFLUENCE", "INFORMATION", "INITIATIVE",
            "INJURY", "INSECT", "INSIDE", "INSPECTION", "INSTANCE", "INSTRUCTION", "INSURANCE", "INTELLIGENCE",
            "INTENTION", "INTERACTION", "INTEREST", "INTERNET", "INTERVIEW", "INTRODUCTION", "INVESTMENT", "ISSUE",
            "ITEM", "JOB", "JOINT", "JOURNAL", "JOURNEY", "JOY", "JUDGE", "JUDGMENT",
            "JUICE", "JUMP", "JURY", "JUSTICE", "KEY", "KEYBOARD", "KID", "KITCHEN",
            "KNEE", "KNIFE", "KNOWLEDGE", "LABORATORY", "LACK", "LAKE", "LAND", "LANGUAGE",
            "LAP", "LAW", "LAWYER", "LAYER", "LEADER", "LEADERSHIP", "LEAGUE", "LEATHER",
            "LEG", "LENGTH", "LESSON", "LETTER", "LEVEL", "LIBRARY", "LICENSE", "LIE",
            "LIFT", "LINE", "LINK", "LIST", "LITERATURE", "LOCATION", "LOCK", "LOG",
            "LOOK", "LOSS", "LOVE", "LUCK", "LUNCH", "MACHINE", "MAGAZINE", "MAGIC",
            "MAIL", "MAINTENANCE", "MAJOR", "MAJORITY", "MAKER", "MALE", "MALL", "MAN",
            "MANAGEMENT", "MANAGER", "MANNER", "MANUFACTURER", "MAP", "MARCH", "MARK", "MARKET",
            "MARRIAGE", "MATERIAL", "MATHEMATICS", "MATTER", "MAXIMUM", "MEAL", "MEANING", "MEANS",
            "MEASURE", "MEAT", "MEDIA", "MEDICINE", "MEDIUM", "MEETING", "MEMBER", "MEMBERSHIP",
            "MEMORY", "MESSAGE", "METHOD", "MIDDLE", "MILK", "MIND", "MINE", "MINIMUM",
            "MINOR", "MINUTE", "MIRROR", "MISSION", "MISTAKE", "MIX", "MODEL", "MONEY",
            "MONITOR", "MONTH", "MOOD", "MORNING", "MOTHER", "MOTOR", "MOUNTAIN", "MOUSE",
            "MOUTH", "MOVE", "MOVEMENT", "MOVIE", "MUSCLE", "MUSIC", "NAIL", "NAME",
            "NATION", "NATURE", "NECK", "NEED", "NEGOTIATION", "NEIGHBOR", "NEIGHBORHOOD", "NETWORK",
            "NEWS", "NEWSPAPER", "NIGHT", "NOISE", "NORMAL", "NORTH", "NOSE", "NOTE",
            "NOTHING", "NOTICE", "NUMBER", "NURSE", "OBJECT", "OBJECTIVE", "OBLIGATION", "OBSERVATION",
            "OCCASION", "OCEAN", "OFFER", "OFFICE", "OFFICER", "OIL", "OPERATION", "OPINION",
            "OPPORTUNITY", "OPTION", "ORANGE", "ORDER", "ORGANIZATION", "ORIGINAL", "OTHER", "OUTCOME",
            "OUTPUT", "OUTSIDE", "OWNER", "PAGE", "PAIN", "PAINTING", "PAIR", "PANEL",
            "PAPER", "PARENT", "PARK", "PARKING", "PART", "PARTICIPANT", "PARTICIPATION", "PARTICULAR",
            "PARTNER", "PARTNERSHIP", "PARTY", "PASSAGE", "PASSENGER", "PASSION", "PASSWORD", "PAST",
            "PATH", "PATIENCE", "PATIENT", "PATTERN", "PAYMENT", "PEACE", "PEAK", "PENALTY",
            "PEOPLE", "PERCENTAGE", "PERCEPTION", "PERFORMANCE", "PERIOD", "PERMISSION", "PERSON", "PERSONALITY",
            "PERSPECTIVE", "PHONE", "PHOTO", "PHOTOGRAPH", "PHRASE", "PHYSICAL", "PHYSICS", "PIANO",
            "PICTURE", "PIECE", "PLACE", "PLAN", "PLANE", "PLANT", "PLASTIC", "PLATE",
            "PLATFORM", "PLAYER", "PLEASURE", "PLOT", "POEM", "POET", "POETRY", "POINT",
            "POLICE", "POLICY", "POLITICS", "POLLUTION", "POOL", "POPULATION", "POSITION", "POSSIBILITY",
            "POST", "POTENTIAL", "POUND", "POWER", "PRACTICE", "PREFERENCE", "PREPARATION", "PRESENCE",
            "PRESENT", "PRESENTATION", "PRESIDENT", "PRESSURE", "PRICE", "PRIDE", "PRIMARY", "PRINCIPLE",
            "PRIORITY", "PRIVACY", "PRIVATE", "PRIZE", "PROBLEM", "PROCEDURE", "PROCESS", "PRODUCT",
            "PRODUCTION", "PROFESSION", "PROFESSOR", "PROFIT", "PROGRAM", "PROJECT", "PROMISE", "PROPERTY",
            "PROPOSAL", "PROTECTION", "PSYCHOLOGY", "PUBLIC", "PURPOSE", "PUSH", "QUALITY", "QUANTITY",
            
            // Common English Nouns (Q-Z)
            "QUARTER", "QUESTION", "RADIO", "RAIN", "RANGE", "RATE", "RATIO", "RAW",
            "REACH", "REACTION", "READING", "REALITY", "REASON", "RECEIPT", "RECEPTION", "RECOGNITION",
            "RECOMMENDATION", "RECORD", "RECORDING", "RECOVERY", "REFERENCE", "REFLECTION", "REFORM", "REGION",
            "RELATION", "RELATIONSHIP", "RELATIVE", "RELEASE", "RELIGION", "REMOTE", "REMOVAL", "REPAIR",
            "REPEAT", "REPLACEMENT", "REPLY", "REPORT", "REPRESENTATIVE", "REPUTATION", "REQUEST", "REQUIREMENT",
            "RESEARCH", "RESERVE", "RESIDENT", "RESOLUTION", "RESOURCE", "RESPECT", "RESPONSE", "RESPONSIBILITY",
            "REST", "RESTAURANT", "RESULT", "RETAIL", "RETURN", "REVENUE", "REVIEW", "REVOLUTION",
            "REWARD", "RHYTHM", "RICE", "RIDE", "RING", "RISK", "RIVER", "ROAD",
            "ROCK", "ROLE", "ROLL", "ROOF", "ROOM", "ROOT", "ROPE", "ROUND",
            "ROUTE", "ROW", "RULE", "SAFETY", "SALARY", "SALE", "SAMPLE", "SCALE",
            "SCENE", "SCHEDULE", "SCHEME", "SCHOOL", "SCIENCE", "SCOPE", "SCORE", "SCREEN",
            "SCRIPT", "SEARCH", "SEASON", "SEAT", "SECOND", "SECRET", "SECTION", "SECURITY",
            "SELECTION", "SELF", "SENSE", "SENTENCE", "SERIES", "SERVICE", "SESSION", "SETTING",
            "SHAPE", "SHARE", "SHEET", "SHELTER", "SHIP", "SHIRT", "SHOCK", "SHOE",
            "SHOP", "SHOPPING", "SHOULDER", "SHOW", "SIDE", "SIGHT", "SIGN", "SIGNAL",
            "SIGNATURE", "SILENCE", "SILVER", "SIMILARITY", "SISTER", "SITE", "SITUATION", "SIZE",
            "SKILL", "SKIN", "SKY", "SLEEP", "SLICE", "SLIDE", "SMOKE", "SNOW",
            "SOCIETY", "SOCK", "SOFTWARE", "SOIL", "SOLUTION", "SON", "SONG", "SORT",
            "SOUL", "SOURCE", "SOUTH", "SPACE", "SPARE", "SPEAKER", "SPECIAL", "SPECIALIST",
            "SPECIES", "SPEECH", "SPEED", "SPELL", "SPIRIT", "SPORT", "SPOT", "SPREAD",
            "SPRING", "SQUARE", "STAFF", "STAGE", "STANDARD", "STAR", "START", "STATE",
            "STATEMENT", "STATION", "STATUS", "STEP", "STICK", "STOCK", "STOMACH", "STONE",
            "STOP", "STORAGE", "STORE", "STORM", "STORY", "STRATEGY", "STREET", "STRENGTH",
            "STRESS", "STRING", "STRUCTURE", "STRUGGLE", "STUDENT", "STUDIO", "STUDY", "STYLE",
            "SUBJECT", "SUBSTANCE", "SUCCESS", "SUGAR", "SUGGESTION", "SUIT", "SUMMER", "SUN",
            "SUPPLY", "SUPPORT", "SURFACE", "SURGERY", "SURPRISE", "SURVEY", "SURVIVAL", "SUSPECT",
            "SWEET", "SWIMMING", "SWING", "SWITCH", "SYMBOL", "SYSTEM", "TABLE", "TALK",
            "TANK", "TAPE", "TARGET", "TASK", "TASTE", "TAX", "TEA", "TEAM",
            "TECHNOLOGY", "TELEPHONE", "TELEVISION", "TEMPERATURE", "TEMPLE", "TENNIS", "TENSION", "TERM",
            "TEST", "TEXT", "THANKS", "THEATER", "THEME", "THEORY", "THING", "THOUGHT",
            "THREAD", "THREAT", "THROAT", "TICKET", "TIE", "TILL", "TITLE", "TODAY",
            "TOE", "TOMORROW", "TONGUE", "TONIGHT", "TOOL", "TOOTH", "TOP", "TOPIC",
            "TOTAL", "TOUCH", "TOUR", "TOWN", "TRACK", "TRADE", "TRADITION", "TRAFFIC",
            "TRAINING", "TRANSFER", "TRANSFORMATION", "TRANSLATION", "TRANSPORT", "TRAVEL", "TREATMENT", "TREE",
            "TRIAL", "TRIANGLE", "TRICK", "TRIP", "TROUBLE", "TRUCK", "TRUST", "TRUTH",
            "TRY", "TUNE", "TURN", "TWIST", "TYPE", "UNCLE", "UNDERSTANDING", "UNION",
            "UNIT", "UNIVERSITY", "UPDATE", "UPPER", "USE", "USER", "VALUE", "VARIATION",
            "VARIETY", "VEHICLE", "VERSION", "VIDEO", "VIEW", "VILLAGE", "VIRUS", "VISIT",
            "VISUAL", "VOICE", "VOLUME", "WAIT", "WALK", "WALL", "WASTE", "WATCH",
            "WAVE", "WAY", "WEALTH", "WEAPON", "WEATHER", "WEB", "WEBSITE", "WEDDING",
            "WEEK", "WEIGHT", "WEST", "WHEEL", "WIDTH", "WIFE", "WILL", "WIN",
            "WIND", "WINDOW", "WINE", "WING", "WINNER", "WINTER", "WIRE", "WISH",
            "WITNESS", "WOMAN", "WONDER", "WOOD", "WORD", "WORK", "WORKER", "WORKING",
            "WORLD", "WORRY", "WORTH", "WRITING", "YARD", "YEAR", "YESTERDAY", "YOUTH",
            "ZONE", "ZOO",
            
            // Common English Verbs
            "ACCEPT", "ACCESS", "ACHIEVE", "ACQUIRE", "ACT", "ADD", "ADJUST", "ADMIT",
            "ADOPT", "ADVANCE", "ADVISE", "AFFECT", "AFFORD", "AGREE", "AIM", "ALLOW",
            "ALTER", "ANALYZE", "ANNOUNCE", "ANSWER", "ANTICIPATE", "APOLOGIZE", "APPEAR", "APPLY",
            "APPROACH", "APPROVE", "ARGUE", "ARISE", "ARRANGE", "ARREST", "ARRIVE", "ASK",
            "ASSESS", "ASSIST", "ASSUME", "ASSURE", "ATTACH", "ATTACK", "ATTEMPT", "ATTEND",
            "ATTRACT", "AVOID", "AWARD", "BACKUP", "BALANCE", "BAN", "BASE", "BEAT",
            "BECOME", "BEGIN", "BEHAVE", "BELIEVE", "BELONG", "BENEFIT", "BET", "BIND",
            "BITE", "BLAME", "BLOCK", "BLOW", "BOARD", "BOAST", "BOIL", "BOOK",
            "BOOST", "BORROW", "BOTHER", "BOUNCE", "BOW", "BREAK", "BREATHE", "BREED",
            "BRIDGE", "BRIEF", "BRING", "BROADCAST", "BUILD", "BURN", "BURST", "BURY",
            "BUY", "CALCULATE", "CALL", "CALM", "CANCEL", "CAPTURE", "CARE", "CARRY",
            "CARVE", "CAST", "CATCH", "CAUSE", "CELEBRATE", "CHALLENGE", "CHANGE", "CHARGE",
            "CHASE", "CHECK", "CHEER", "CHOOSE", "CLAIM", "CLAP", "CLARIFY", "CLEAN",
            "CLEAR", "CLICK", "CLIMB", "CLOSE", "COACH", "COLLECT", "COMBINE", "COME",
            "COMMENT", "COMMIT", "COMMUNICATE", "COMPARE", "COMPETE", "COMPLAIN", "COMPLETE", "CONCENTRATE",
            "CONCERN", "CONCLUDE", "CONDUCT", "CONFIRM", "CONFUSE", "CONNECT", "CONSIDER", "CONSIST",
            "CONTACT", "CONTAIN", "CONTINUE", "CONTROL", "CONVERT", "COOK", "COOL", "COPY",
            "CORRECT", "COST", "COUNT", "COVER", "CRACK", "CRASH", "CREATE", "CROSS",
            "CRY", "CURE", "CUT", "CYCLE", "DAMAGE", "DANCE", "DATE", "DEAL",
            "DEBATE", "DECIDE", "DECLARE", "DECORATE", "DECREASE", "DEFINE", "DELIVER", "DEMAND",
            "DEMONSTRATE", "DENY", "DEPEND", "DESCRIBE", "DESIGN", "DESTROY", "DETAIL", "DETECT",
            "DETERMINE", "DEVELOP", "DIE", "DIFFER", "DIRECT", "DISAPPEAR", "DISCOVER", "DISCUSS",
            "DISPLAY", "DISTRIBUTE", "DIVE", "DIVIDE", "DONATE", "DOUBT", "DOWNLOAD", "DRAG",
            "DRAW", "DREAM", "DRESS", "DRINK", "DRIVE", "DROP", "DRY", "DUMP",
            "EARN", "EAT", "EDUCATE", "ELIMINATE", "EMERGE", "EMPLOY", "ENABLE", "ENCOURAGE",
            "END", "ENGAGE", "ENGINEER", "ENHANCE", "ENJOY", "ENSURE", "ENTER", "ENTERTAIN",
            "ESCAPE", "ESTABLISH", "ESTIMATE", "EVALUATE", "EXAMINE", "EXCEED", "EXCHANGE", "EXCLUDE",
            "EXCUSE", "EXECUTE", "EXERCISE", "EXIST", "EXIT", "EXPAND", "EXPECT", "EXPERIENCE",
            "EXPERIMENT", "EXPLAIN", "EXPLORE", "EXPRESS", "EXTEND", "FACE", "FAIL", "FALL",
            "FASCINATE", "FEAR", "FEATURE", "FEED", "FEEL", "FETCH", "FIGHT", "FIGURE",
            "FILL", "FILTER", "FIND", "FINISH", "FIRE", "FIT", "FIX", "FLASH",
            "FLEE", "FLY", "FOCUS", "FOLD", "FOLLOW", "FORCE", "FORGET", "FORGIVE",
            "FORM", "FORWARD", "FRAME", "FREE", "FREEZE", "FUND", "GAIN", "GATHER",
            "GENERATE", "GET", "GIVE", "GLANCE", "GRAB", "GRANT", "GROW", "GUARD",
            "GUESS", "GUIDE", "HANDLE", "HANG", "HAPPEN", "HATE", "HAVE", "HEAD",
            "HEAL", "HEAR", "HEAT", "HELP", "HIDE", "HIT", "HOLD", "HONOR",
            "HOPE", "HOST", "HUG", "HUNT", "HURRY", "HURT", "IDENTIFY", "IGNORE",
            "ILLUSTRATE", "IMAGINE", "IMPACT", "IMPLEMENT", "IMPLY", "IMPORT", "IMPROVE", "INCLUDE",
            "INCREASE", "INDICATE", "INFLUENCE", "INFORM", "INJECT", "INJURE", "INSERT", "INSPECT",
            "INSPIRE", "INSTALL", "INSTRUCT", "INTEGRATE", "INTEND", "INTERACT", "INTEREST", "INTERPRET",
            "INTERRUPT", "INTRODUCE", "INVEST", "INVITE", "INVOLVE", "ISSUE", "JOIN", "JOKE",
            "JUDGE", "JUMP", "JUSTIFY", "KEEP", "KICK", "KILL", "KISS", "KNOCK",
            "KNOW", "LABEL", "LACK", "LAND", "LAST", "LAUGH", "LAUNCH", "LAY",
            "LEAD", "LEAN", "LEARN", "LEAVE", "LEND", "LET", "LEVEL", "LIE",
            "LIFT", "LIGHT", "LIKE", "LIMIT", "LINK", "LIST", "LISTEN", "LIVE",
            "LOAD", "LOCATE", "LOCK", "LOG", "LOOK", "LOSE", "LOVE", "LOWER",
            "MAINTAIN", "MAKE", "MANAGE", "MANUFACTURE", "MAP", "MARK", "MARKET", "MARRY",
            "MATCH", "MATTER", "MEAN", "MEASURE", "MEET", "MELT", "MENTION", "MIX",
            "MODEL", "MODIFY", "MONITOR", "MOTIVATE", "MOVE", "MULTIPLY", "MURDER", "NAME",
            "NAVIGATE", "NEED", "NEGOTIATE", "NETWORK", "NOTICE", "NOTIFY", "OBSERVE", "OBTAIN",
            "OCCUR", "OFFER", "OPEN", "OPERATE", "ORDER", "ORGANIZE", "OVERCOME", "OWE",
            "OWN", "PACK", "PAINT", "PARK", "PARTICIPATE", "PASS", "PAY", "PEAK",
            "PERFORM", "PERMIT", "PICK", "PICTURE", "PLACE", "PLAN", "PLANT", "PLAY",
            "PLEASE", "PLOT", "POINT", "POLISH", "POPULATE", "POSITION", "POSSESS", "POST",
            "POUR", "PRACTICE", "PRAISE", "PRAY", "PREDICT", "PREFER", "PREPARE", "PRESENT",
            "PRESERVE", "PRESS", "PREVENT", "PRINT", "PROCESS", "PRODUCE", "PROGRAM", "PROJECT",
            "PROMISE", "PROMOTE", "PROTECT", "PROVE", "PROVIDE", "PUBLISH", "PULL", "PUNCH",
            "PURCHASE", "PURSUE", "PUSH", "PUT", "QUALIFY", "QUESTION", "QUIT", "QUOTE",
            "RACE", "RAISE", "RANGE", "RANK", "RATE", "REACH", "READ", "REALIZE",
            "RECALL", "RECEIVE", "RECOGNIZE", "RECOMMEND", "RECORD", "RECOVER", "RECYCLE", "REDUCE",
            "REFER", "REFLECT", "REFUSE", "REGARD", "REGISTER", "REGRET", "REJECT", "RELATE",
            "RELAX", "RELEASE", "RELY", "REMAIN", "REMEMBER", "REMIND", "REMOVE", "RENT",
            "REPAIR", "REPEAT", "REPLACE", "REPLY", "REPORT", "REPRESENT", "REQUEST", "REQUIRE",
            "RESCUE", "RESEARCH", "RESERVE", "RESIST", "RESOLVE", "RESPECT", "RESPOND", "REST",
            "RESTORE", "RESTRICT", "RESULT", "RETIRE", "RETURN", "REVEAL", "REVIEW", "REWARD",
            "RIDE", "RING", "RISE", "RISK", "ROLL", "ROTATE", "RUB", "RULE",
            "RUN", "RUSH", "SACRIFICE", "SAIL", "SATISFY", "SAVE", "SAY", "SCALE",
            "SCAN", "SCHEDULE", "SCREAM", "SEARCH", "SECURE", "SEE", "SEEK", "SEEM",
            "SELECT", "SELL", "SEND", "SENSE", "SEPARATE", "SERVE", "SET", "SETTLE",
            "SHAKE", "SHAPE", "SHARE", "SHIFT", "SHINE", "SHOCK", "SHOOT", "SHOP",
            "SHOUT", "SHOW", "SHUT", "SIGN", "SING", "SIT", "SKIP", "SLEEP",
            "SLIDE", "SLIP", "SLOW", "SMILE", "SMOKE", "SNAP", "SOLVE", "SORT",
            "SOUND", "SPARE", "SPEAK", "SPECIFY", "SPEND", "SPIN", "SPLIT", "SPREAD",
            "SQUEEZE", "STAB", "STACK", "STAFF", "STAGE", "STAIN", "STAMP", "STAND",
            "STARE", "START", "STATE", "STAY", "STEAL", "STEP", "STICK", "STIMULATE",
            "STING", "STIR", "STOCK", "STOP", "STORE", "STORM", "STRETCH", "STRIKE",
            "STRIP", "STROKE", "STRUCTURE", "STRUGGLE", "STUDY", "STUFF", "SUBMIT", "SUCCEED",
            "SUCK", "SUFFER", "SUGGEST", "SUIT", "SUMMARIZE", "SUPPLY", "SUPPORT", "SUPPOSE",
            "SURPRISE", "SURROUND", "SURVIVE", "SUSPECT", "SUSTAIN", "SWALLOW", "SWAP", "SWEAR",
            "SWEEP", "SWIM", "SWING", "SWITCH", "TAKE", "TALK", "TAP", "TARGET",
            "TASTE", "TEACH", "TEAR", "TELL", "TEND", "TEST", "THANK", "THINK",
            "THROW", "THRUST", "TICK", "TIE", "TIGHTEN", "TIME", "TIP", "TIRE",
            "TOUCH", "TOUR", "TRACE", "TRACK", "TRADE", "TRAIN", "TRANSFER", "TRANSFORM",
            "TRANSLATE", "TRANSPORT", "TRAP", "TRAVEL", "TREAT", "TRICK", "TRIP", "TRUST",
            "TRY", "TUNE", "TURN", "TWIST", "TYPE", "UNDERSTAND", "UNITE", "UNLOCK",
            "UPDATE", "UPGRADE", "UPLOAD", "USE", "VALIDATE", "VALUE", "VARY", "VERIFY",
            "VISIT", "VOLUNTEER", "VOTE", "WAIT", "WAKE", "WALK", "WANT", "WARM",
            "WARN", "WASH", "WASTE", "WATCH", "WAVE", "WEAR", "WEIGH", "WELCOME",
            "WIN", "WIND", "WIPE", "WISH", "WITHDRAW", "WITNESS", "WONDER", "WORK",
            "WORRY", "WORSHIP", "WRITE", "YELL", "YIELD",
            
            // Common English Adjectives
            "ABLE", "ABSOLUTE", "ACCURATE", "ACTIVE", "ACTUAL", "ADDITIONAL", "ADEQUATE", "ADVANCED",
            "AGGRESSIVE", "ALIVE", "ALTERNATIVE", "AMAZING", "ANCIENT", "ANGRY", "ANNUAL", "ANOTHER",
            "ANXIOUS", "APPARENT", "APPROPRIATE", "AVAILABLE", "AVERAGE", "AWARE", "BAD", "BASIC",
            "BEAUTIFUL", "BIG", "BITTER", "BLACK", "BLANK", "BLIND", "BLUE", "BOLD",
            "BORN", "BOTH", "BRIEF", "BRIGHT", "BRILLIANT", "BROAD", "BROKEN", "BROWN",
            "BUSY", "CALM", "CAPABLE", "CAREFUL", "CENTRAL", "CERTAIN", "CHEAP", "CHEMICAL",
            "CLASSIC", "CLEAN", "CLEAR", "CLOSE", "COLD", "COMFORTABLE", "COMMON", "COMPETITIVE",
            "COMPLETE", "COMPLEX", "CONFIDENT", "CONFUSED", "CONSERVATIVE", "CONSISTENT", "CONSTANT", "CONTEMPORARY",
            "COOL", "CORRECT", "CRAZY", "CREATIVE", "CRIMINAL", "CRITICAL", "CULTURAL", "CURIOUS",
            "CURRENT", "CUTE", "DANGEROUS", "DARK", "DEAD", "DEAR", "DEEP", "DEMOCRATIC",
            "DEPENDENT", "DIFFERENT", "DIFFICULT", "DIGITAL", "DIRECT", "DIRTY", "DOMESTIC", "DRAMATIC",
            "DRY", "DUE", "EARLY", "EASTERN", "EASY", "ECONOMIC", "EDUCATIONAL", "EFFECTIVE",
            "EFFICIENT", "ELECTRICAL", "ELECTRONIC", "ELEGANT", "EMERGENCY", "EMOTIONAL", "EMPTY", "ENGAGED",
            "ENGLISH", "ENORMOUS", "ENOUGH", "ENTIRE", "ENVIRONMENTAL", "EQUAL", "ESSENTIAL", "EUROPEAN",
            "EVEN", "EVERY", "EXACT", "EXCELLENT", "EXCITING", "EXISTING", "EXPENSIVE", "EXPERIENCED",
            "EXPERT", "EXPRESS", "EXTERNAL", "EXTRA", "EXTREME", "FAIR", "FALSE", "FAMILIAR",
            "FAMOUS", "FAR", "FAST", "FAT", "FAVORITE", "FEDERAL", "FEMALE", "FEW",
            "FIELD", "FINAL", "FINANCIAL", "FINE", "FIRM", "FIRST", "FIT", "FIXED",
            "FLAT", "FOREIGN", "FORMAL", "FORMER", "FORTUNATE", "FORWARD", "FREE", "FREQUENT",
            "FRESH", "FRIENDLY", "FRONT", "FROZEN", "FULL", "FUNNY", "FUTURE", "GENERAL",
            "GENEROUS", "GENTLE", "GENUINE", "GERMAN", "GLAD", "GLOBAL", "GOLDEN", "GOOD",
            "GRAND", "GREAT", "GREEN", "GROSS", "GUILTY", "HAPPY", "HARD", "HEALTHY",
            "HEAVY", "HIGH", "HISTORICAL", "HOT", "HUGE", "HUMAN", "HUNGRY", "IDEAL",
            "ILLEGAL", "IMMEDIATE", "IMPORTANT", "IMPOSSIBLE", "IMPRESSIVE", "INDEPENDENT", "INDIVIDUAL", "INDUSTRIAL",
            "INEVITABLE", "INFINITE", "INFORMAL", "INITIAL", "INNER", "INNOCENT", "INTELLIGENT", "INTERESTING",
            "INTERNAL", "INTERNATIONAL", "INTIMATE", "INVOLVED", "JEALOUS", "JUNIOR", "KEY", "KIND",
            "KNOWN", "LARGE", "LAST", "LATE", "LATER", "LATTER", "LAZY", "LEADING",
            "LEFT", "LEGAL", "LESS", "LIABLE", "LIBERAL", "LIKELY", "LIMITED", "LITTLE",
            "LIVE", "LOCAL", "LOGICAL", "LONELY", "LONG", "LOOSE", "LOUD", "LOW",
            "LUCKY", "MAD", "MAGIC", "MAGNETIC", "MAIN", "MAJOR", "MALE", "MANY",
            "MASSIVE", "MAXIMUM", "MEAN", "MEDICAL", "MEDIUM", "MENTAL", "MIDDLE", "MILITARY",
            "MINIMUM", "MINOR", "MISSING", "MIXED", "MOBILE", "MODERN", "MODEST", "MORAL",
            "MOST", "MULTIPLE", "MUSICAL", "MYSTERIOUS", "NAKED", "NARROW", "NATIONAL", "NATIVE",
            "NATURAL", "NEAR", "NEAT", "NECESSARY", "NEGATIVE", "NERVOUS", "NEW", "NEXT",
            "NICE", "NOBLE", "NORMAL", "NORTHERN", "NUCLEAR", "NUMEROUS", "OBVIOUS", "ODD",
            "OFFICIAL", "OLD", "ONLY", "OPEN", "OPPOSITE", "OPTIONAL", "ORAL", "ORANGE",
            "ORDINARY", "ORGANIC", "ORGANIZED", "ORIGINAL", "OTHER", "OUTDOOR", "OUTSIDE", "OVERALL",
            "OWN", "PACIFIC", "PARALLEL", "PARTIAL", "PARTICULAR", "PAST", "PATIENT", "PEACEFUL",
            "PERFECT", "PERMANENT", "PERSONAL", "PHYSICAL", "PINK", "PLAIN", "PLASTIC", "PLEASANT",
            "PLENTY", "POLITICAL", "POOR", "POPULAR", "POSITIVE", "POSSIBLE", "POTENTIAL", "POWERFUL",
            "PRACTICAL", "PRECISE", "PREGNANT", "PRESENT", "PREVIOUS", "PRIMARY", "PRIME", "PRINCIPAL",
            "PRIOR", "PRIVATE", "PROFESSIONAL", "PROPER", "PROTECTIVE", "PROUD", "PUBLIC", "PURE",
            "PURPLE", "QUALIFIED", "QUICK", "QUIET", "RANDOM", "RAPID", "RARE", "RAW",
            "READY", "REAL", "REALISTIC", "REASONABLE", "RECENT", "REGIONAL", "REGULAR", "RELATIVE",
            "RELEVANT", "RELIABLE", "RELIGIOUS", "REMARKABLE", "REMOTE", "REPRESENTATIVE", "RESPONSIBLE", "RICH",
            "RIGHT", "ROUGH", "ROUND", "ROYAL", "RURAL", "RUSSIAN", "SAFE", "SAME",
            "SATISFIED", "SCARED", "SCIENTIFIC", "SECOND", "SECRET", "SECURE", "SENIOR", "SENSITIVE",
            "SEPARATE", "SERIOUS", "SEVERAL", "SEVERE", "SEXUAL", "SHARP", "SHORT", "SICK",
            "SIGNIFICANT", "SILENT", "SILLY", "SILVER", "SIMILAR", "SIMPLE", "SINGLE", "SLIGHT",
            "SLOW", "SMALL", "SMART", "SMOOTH", "SOCIAL", "SOFT", "SOLID", "SOME",
            "SORRY", "SOUTHERN", "SPARE", "SPECIAL", "SPECIFIC", "SPIRITUAL", "STABLE", "STANDARD",
            "STILL", "STRANGE", "STRICT", "STRONG", "STUPID", "SUBSEQUENT", "SUBSTANTIAL", "SUCCESSFUL",
            "SUDDEN", "SUFFICIENT", "SUITABLE", "SUPER", "SURE", "SURPRISED", "SWEET", "TALL",
            "TECHNICAL", "TEMPORARY", "TERRIBLE", "THICK", "THIN", "THIRD", "TINY", "TOP",
            "TOTAL", "TOUGH", "TRADITIONAL", "TRUE", "TYPICAL", "UGLY", "UNABLE", "UNEXPECTED",
            "UNFAIR", "UNHAPPY", "UNIQUE", "UNIVERSAL", "UNKNOWN", "UNLIKELY", "UNUSUAL", "UPPER",
            "UPSET", "URBAN", "URGENT", "USED", "USEFUL", "USUAL", "VALUABLE", "VARIOUS",
            "VAST", "VIOLENT", "VIRTUAL", "VISIBLE", "VISUAL", "VITAL", "WARM", "WEAK",
            "WEALTHY", "WEIRD", "WELCOME", "WESTERN", "WET", "WHITE", "WHOLE", "WIDE",
            "WILD", "WILLING", "WISE", "WONDERFUL", "WOODEN", "WORTH", "WRONG", "YELLOW",
            "YOUNG"
        );
    }
    
    /**
     * Latin words and phrases commonly used in paranormal and occult contexts
     */
    private List<String> getLatinWords() {
        return Arrays.asList(
            // Death and Afterlife
            "MORS", "MORTIS", "MORTUUS", "CADAVER", "SEPULCRUM", "TUMULUS", "REQUIEM", "REQUIESCAT",
            "DEFUNCTUS", "OBITUS", "EXITUS", "FINIS", "TERMINUS", "ULTIMUM", "PERPETUUM", "AETERNUM",
            
            // Spirits and Souls
            "SPIRITUS", "ANIMA", "ANIMUS", "UMBRA", "LARVÆ", "MANES", "LEMURES", "GENIUS",
            "DAEMON", "NUMEN", "PHANTASMA", "SPECTRUM", "APPARITIO", "MANIFESTATIO", "PRÆSENTIA", "ESSENTIA",
            
            // Dark and Evil
            "MALUS", "MALUM", "DIABOLUS", "SATAN", "DAEMON", "INFERNUS", "GEHENNA", "TARTARUS",
            "TENEBRAE", "OBSCURUS", "NIGER", "ATER", "NOCTURNUS", "SINISTER", "MALEDICTUS", "DAMNATUS",
            
            // Religious and Sacred
            "SANCTUS", "SACER", "BENEDICTUS", "DIVINUS", "CAELESTIS", "ANGELUS", "SERAPH", "CHERUB",
            "GLORIA", "HOSANNA", "ALLELUIA", "AMEN", "PAX", "LUX", "VERITAS", "VITA",
            
            // Magic and Occult
            "MAGIA", "MAGICUS", "INCANTAMENTUM", "CARMEN", "FASCINUM", "VENEFICIUM", "SORTILEGE", "AUGURY",
            "AUSPICIUM", "OMEN", "PORTENTUM", "PRODIGIUM", "MYSTERIUM", "ARCANUM", "OCCULTUS", "SECRETUM",
            
            // Time and Eternity
            "TEMPUS", "HORA", "DIES", "NOX", "AURORA", "VESPER", "MERIDIES", "MEDIUM",
            "MOMENTUM", "INSTANS", "DURATIO", "CONTINUITAS", "INFINITAS", "SEMPITERNUS", "IMMORTALIS", "PERPETUUS",
            
            // Common Latin Phrases in Paranormal Context
            "VENI", "VIDI", "VICI", "MEMENTO MORI", "CARPE DIEM", "AD ASTRA", "PER ASPERA",
            "IN NOMINE", "DOMINUS", "PATER NOSTER", "AVE MARIA", "KYRIE ELEISON", "MISERERE",
            "REQUIESCAT IN PACE", "VALE", "SALVE", "ECCE HOMO", "STABAT MATER", "DIES IRAE"
        );
    }
}