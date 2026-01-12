# =========================
# Configuration
# =========================

JAVAC   = javac
JAVA    = java

BIN_DIR = bin
LIB_DIR = lib
OUT_DIR = out

# JFreeChart
JARS = $(LIB_DIR)/jfreechart-1.5.4.jar:$(LIB_DIR)/jcommon-1.0.24.jar

# =========================
# Sources
# =========================

SRC_ALL := $(shell find algorithms benchmark core util experimentation -name "*.java")

# Core + benchmark + util + algorithms (sans expérimentation graphique)
SRC_CORE := $(shell find algorithms benchmark core util -name "*.java")

# Expérimentation (JFreeChart)
SRC_EXP := $(shell find experimentation -name "*.java")

# =========================
# Targets
# =========================

.PHONY: all compile compile_exp benchmark plot clean

all: compile

# -------------------------
# Compilation cœur
# -------------------------
compile:
	@echo ">> Compilation du core (algorithmes + util + benchmark)..."
	@mkdir -p $(BIN_DIR)
	@$(JAVAC) -d $(BIN_DIR) $(SRC_CORE)
	@echo ">> OK."

# -------------------------
# Compilation expérimentation
# -------------------------
compile_exp:
	@echo ">> Compilation des outils d'expérimentation (JFreeChart)..."
	@mkdir -p $(BIN_DIR)
	@$(JAVAC) -cp "$(BIN_DIR):$(JARS)" -d $(BIN_DIR) $(SRC_EXP)
	@echo ">> OK."

# -------------------------
# Lancer les benchmarks
# -------------------------
benchmark: compile
	@echo ">> Lancement des benchmarks..."
	@mkdir -p $(OUT_DIR)
	@$(JAVA) -cp "$(BIN_DIR)" benchmark.ExperimentLauncher
	@echo ">> Benchmarks terminés."

# -------------------------
# Génération des courbes
# -------------------------
plot: compile compile_exp
	@echo ">> Génération des courbes..."
	@mkdir -p $(OUT_DIR)/plots
	@$(JAVA) -cp "$(BIN_DIR):$(JARS)" experimentation.PlotSortingCurves
	@$(JAVA) -cp "$(BIN_DIR):$(JARS)" experimentation.PlotTheoreticalComplexities
	@echo ">> Courbes générées."

# -------------------------
# Nettoyage
# -------------------------
clean:
	@echo ">> Nettoyage du projet..."
	@rm -rf $(BIN_DIR)/*
	@rm -rf $(OUT_DIR)/*
	@echo ">> Clean terminé."
