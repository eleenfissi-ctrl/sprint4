-- ============================================================
-- SCRIPT À EXÉCUTER UNE SEULE FOIS dans MySQL Workbench
-- Corrige la table user qui a un mauvais schéma (auto_increment sans PK)
-- ============================================================
USE spring_db;

-- 1. Supprimer la table de jointure en premier (dépend de user)
DROP TABLE IF EXISTS user_roles;

-- 2. Supprimer la table user corrompue
DROP TABLE IF EXISTS user;

-- Hibernate va recréer ces tables correctement au prochain démarrage
-- (grâce à ddl-auto=update)
