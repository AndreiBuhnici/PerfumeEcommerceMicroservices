-- Update popular perfumes with placeholder images (publicly accessible)
-- 2 for men, 2 for women

-- Men's Perfumes
-- Dior Sauvage (id=43) - very popular men's fragrance
UPDATE perfume SET
    filename = 'https://placehold.co/300x300/1a1a2e/white?text=Dior+Sauvage',
    description = 'A radically fresh composition, Sauvage is an enticingly smooth blend. Raw and noble all at once, Sauvage is a fragrance that celebrates the freedom of wide open spaces.'
WHERE id = 43;

-- Bleu de Chanel / Chanel Allure Homme Sport (id=28) - iconic men's fragrance
UPDATE perfume SET
    filename = 'https://placehold.co/300x300/16213e/white?text=Chanel+Allure',
    description = 'A woody-fresh composition for men who are attracted by freshness and intensity. A blend of Italian mandarin and Moroccan cedar.'
WHERE id = 28;

-- Women's Perfumes
-- Chanel N5 (id=33) - legendary women's fragrance
UPDATE perfume SET
    filename = 'https://placehold.co/300x300/f8e8d4/black?text=Chanel+N5',
    description = 'The most legendary fragrance in the world. A floral-aldehydic bouquet with notes of ylang-ylang, neroli, and jasmine.'
WHERE id = 33;

-- Dior Jadore (id=44) - popular women's fragrance
UPDATE perfume SET
    filename = 'https://placehold.co/300x300/ffd700/black?text=Dior+Jadore',
    description = 'A glamorous, sensuous fragrance that celebrates femininity. A harmonious blend of floral notes with a voluptuous heart of jasmine and rose.'
WHERE id = 44;

-- Also update a few more popular ones for variety
-- Versace Eros for men (id=103)
UPDATE perfume SET
    filename = 'https://placehold.co/300x300/00bcd4/white?text=Versace+Eros',
    description = 'Versace Eros is a fragrance for a strong, passionate man. Fresh mint leaves and Italian lemon zest with Oriental notes.'
WHERE id = 103;

-- Paco Rabanne 1 Million for men (id=85)
UPDATE perfume SET
    filename = 'https://placehold.co/300x300/ffc107/black?text=1+Million',
    description = 'A fresh and spicy leather fragrance. The embodiment of seduction and audacity with notes of blood mandarin, rose and cinnamon.'
WHERE id = 85;

-- Miss Dior for women (id=45)
UPDATE perfume SET
    filename = 'https://placehold.co/300x300/ffb6c1/black?text=Miss+Dior',
    description = 'An elegant floral fragrance, Miss Dior is a declaration of love and optimism. A couture fragrance enriched with rose and peony.'
WHERE id = 45;

-- Lancome La Vie Est Belle for women (id=83)
UPDATE perfume SET
    filename = 'https://placehold.co/300x300/ff69b4/white?text=La+Vie+Est+Belle',
    description = 'A declaration of happiness and freedom. This iconic fragrance combines iris, patchouli and gourmand notes for a unique signature.'
WHERE id = 83;
