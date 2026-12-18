--
-- PostgreSQL database dump
--

-- Dumped from database version 15.13 (Debian 15.13-1.pgdg120+1)
-- Dumped by pg_dump version 15.13 (Debian 15.13-1.pgdg120+1)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: categories; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.categories (
    id integer NOT NULL,
    name character varying(100) NOT NULL,
    display_as_interest boolean DEFAULT false
);


ALTER TABLE public.categories OWNER TO admin;

--
-- Name: categories_id_seq; Type: SEQUENCE; Schema: public; Owner: admin
--

ALTER TABLE public.categories ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.categories_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: interests; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.interests (
    id integer NOT NULL,
    name character varying(100) NOT NULL,
    category_id integer NOT NULL
);


ALTER TABLE public.interests OWNER TO admin;

--
-- Name: interests_id_seq; Type: SEQUENCE; Schema: public; Owner: admin
--

ALTER TABLE public.interests ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.interests_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: interests_per_profile; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.interests_per_profile (
    profile_id integer NOT NULL,
    interest_id integer,
    category_interest_id integer,
    id integer NOT NULL
);


ALTER TABLE public.interests_per_profile OWNER TO admin;

--
-- Name: interests_per_profile_id_seq; Type: SEQUENCE; Schema: public; Owner: admin
--

ALTER TABLE public.interests_per_profile ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.interests_per_profile_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: password_changes_history; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.password_changes_history (
    date_changed timestamp without time zone NOT NULL,
    user_uid character varying(100) NOT NULL,
    id integer NOT NULL
);


ALTER TABLE public.password_changes_history OWNER TO admin;

--
-- Name: password_change_history_id_seq; Type: SEQUENCE; Schema: public; Owner: admin
--

ALTER TABLE public.password_changes_history ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.password_change_history_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: profiles; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.profiles (
    id integer NOT NULL,
    image_url text,
    user_uid character varying,
    date_of_birth date NOT NULL,
    display_name character varying(100) NOT NULL
);


ALTER TABLE public.profiles OWNER TO admin;

--
-- Name: perfiles_id_seq; Type: SEQUENCE; Schema: public; Owner: admin
--

CREATE SEQUENCE public.perfiles_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE public.perfiles_id_seq OWNER TO admin;

--
-- Name: perfiles_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: admin
--

ALTER SEQUENCE public.perfiles_id_seq OWNED BY public.profiles.id;


--
-- Name: role_changes; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.role_changes (
    user_uid character varying NOT NULL,
    role_id integer NOT NULL,
    granted_at timestamp without time zone DEFAULT now() NOT NULL,
    revoked_at timestamp without time zone,
    id integer NOT NULL
);


ALTER TABLE public.role_changes OWNER TO admin;

--
-- Name: role_changes_id_seq; Type: SEQUENCE; Schema: public; Owner: admin
--

ALTER TABLE public.role_changes ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.role_changes_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: roles; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.roles (
    id integer NOT NULL,
    name character varying(50) NOT NULL
);


ALTER TABLE public.roles OWNER TO admin;

--
-- Name: roles_id_seq; Type: SEQUENCE; Schema: public; Owner: admin
--

CREATE SEQUENCE public.roles_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE public.roles_id_seq OWNER TO admin;

--
-- Name: roles_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: admin
--

ALTER SEQUENCE public.roles_id_seq OWNED BY public.roles.id;


--
-- Name: users; Type: TABLE; Schema: public; Owner: admin
--

CREATE TABLE public.users (
    active boolean DEFAULT true NOT NULL,
    registered_at timestamp without time zone DEFAULT now() NOT NULL,
    email character varying(100),
    uid character varying NOT NULL,
    email_verified boolean DEFAULT false NOT NULL,
    username character varying(100) NOT NULL
);


ALTER TABLE public.users OWNER TO admin;

--
-- Name: profiles id; Type: DEFAULT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.profiles ALTER COLUMN id SET DEFAULT nextval('public.perfiles_id_seq'::regclass);


--
-- Name: roles id; Type: DEFAULT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.roles ALTER COLUMN id SET DEFAULT nextval('public.roles_id_seq'::regclass);


--
-- Data for Name: categories; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.categories (id, name, display_as_interest) FROM stdin;
1	READING	f
2	GAMES	f
4	MUSIC_AND_SOUND	f
6	VINTAGE	f
8	FIGURES_AND_DISPLAY_ITEMS	f
9	SPORTS	f
10	OTHERS	f
3	COLLECTIBLE_CARDS	t
7	ALBUMS_AND_STICKERS	t
5	FRANCHISE_MERCHANDISE	t
\.


--
-- Data for Name: interests; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.interests (id, name, category_id) FROM stdin;
1	BOOKS	1
2	COMICS	1
3	MANGA	1
4	MAGAZINES	1
5	BOARD_GAMES	2
6	PUZZLES	2
7	VIDEO_GAMES_AND_CONSOLES	2
8	VINYLS	4
9	CDS	4
10	CASSETTES	4
11	MUSICIAN_MERCHANDISE	4
12	MUSICAL_INSTRUMENTS	4
13	MAGNETS	6
14	KEYCHAINS	6
15	TABLEWARE	6
16	POSTCARDS_CARDS_STAMPS	6
17	BANKNOTES_AND_COINS	6
18	WATCHES	6
19	JEWELRY	6
20	ACTION_FIGURES	8
21	SCALE_MODELS	8
22	TOYS	8
23	FUNKO	8
24	MINIATURES	8
25	FOOTBALL	9
\.


--
-- Data for Name: interests_per_profile; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.interests_per_profile (profile_id, interest_id, category_interest_id, id) FROM stdin;
\.


--
-- Data for Name: password_changes_history; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.password_changes_history (date_changed, user_uid, id) FROM stdin;
\.


--
-- Data for Name: profiles; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.profiles (id, image_url, user_uid, date_of_birth, display_name) FROM stdin;
\.


--
-- Data for Name: role_changes; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.role_changes (user_uid, role_id, granted_at, revoked_at, id) FROM stdin;
\.


--
-- Data for Name: roles; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.roles (id, name) FROM stdin;
1	ADMIN
2	COLECCIONISTA BASE
\.


--
-- Data for Name: users; Type: TABLE DATA; Schema: public; Owner: admin
--

COPY public.users (active, registered_at, email, uid, email_verified, username) FROM stdin;
\.


--
-- Name: categories_id_seq; Type: SEQUENCE SET; Schema: public; Owner: admin
--

SELECT pg_catalog.setval('public.categories_id_seq', 10, true);


--
-- Name: interests_id_seq; Type: SEQUENCE SET; Schema: public; Owner: admin
--

SELECT pg_catalog.setval('public.interests_id_seq', 25, true);


--
-- Name: interests_per_profile_id_seq; Type: SEQUENCE SET; Schema: public; Owner: admin
--

SELECT pg_catalog.setval('public.interests_per_profile_id_seq', 25, true);


--
-- Name: password_change_history_id_seq; Type: SEQUENCE SET; Schema: public; Owner: admin
--

SELECT pg_catalog.setval('public.password_change_history_id_seq', 2, true);


--
-- Name: perfiles_id_seq; Type: SEQUENCE SET; Schema: public; Owner: admin
--

SELECT pg_catalog.setval('public.perfiles_id_seq', 13, true);


--
-- Name: role_changes_id_seq; Type: SEQUENCE SET; Schema: public; Owner: admin
--

SELECT pg_catalog.setval('public.role_changes_id_seq', 30, true);


--
-- Name: roles_id_seq; Type: SEQUENCE SET; Schema: public; Owner: admin
--

SELECT pg_catalog.setval('public.roles_id_seq', 3, true);


--
-- Name: categories categories_pkey; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.categories
    ADD CONSTRAINT categories_pkey PRIMARY KEY (id);


--
-- Name: interests_per_profile icp_id_pk; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.interests_per_profile
    ADD CONSTRAINT icp_id_pk PRIMARY KEY (id);


--
-- Name: interests interests_pkey; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.interests
    ADD CONSTRAINT interests_pkey PRIMARY KEY (id);


--
-- Name: password_changes_history password_change_history_pkey; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.password_changes_history
    ADD CONSTRAINT password_change_history_pkey PRIMARY KEY (id);


--
-- Name: profiles perfiles_pkey; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.profiles
    ADD CONSTRAINT perfiles_pkey PRIMARY KEY (id);


--
-- Name: role_changes rc_id_pk; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.role_changes
    ADD CONSTRAINT rc_id_pk PRIMARY KEY (id);


--
-- Name: roles roles_nombre_key; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.roles
    ADD CONSTRAINT roles_nombre_key UNIQUE (name);


--
-- Name: roles roles_pkey; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.roles
    ADD CONSTRAINT roles_pkey PRIMARY KEY (id);


--
-- Name: users users_pkey; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_pkey PRIMARY KEY (uid);


--
-- Name: users users_username_unique; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_username_unique UNIQUE (username);


--
-- Name: users usuarios_email_key; Type: CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT usuarios_email_key UNIQUE (email);


--
-- Name: fki_category_id_foreign_key; Type: INDEX; Schema: public; Owner: admin
--

CREATE INDEX fki_category_id_foreign_key ON public.interests USING btree (category_id);


--
-- Name: fki_fk_usuario; Type: INDEX; Schema: public; Owner: admin
--

CREATE INDEX fki_fk_usuario ON public.profiles USING btree (user_uid);


--
-- Name: fki_interests_per_profile_category_id_fkey; Type: INDEX; Schema: public; Owner: admin
--

CREATE INDEX fki_interests_per_profile_category_id_fkey ON public.interests_per_profile USING btree (category_interest_id);


--
-- Name: fki_interests_per_profile_interest_id_fkey; Type: INDEX; Schema: public; Owner: admin
--

CREATE INDEX fki_interests_per_profile_interest_id_fkey ON public.interests_per_profile USING btree (interest_id);


--
-- Name: fki_interests_per_profile_profile_id_fkey; Type: INDEX; Schema: public; Owner: admin
--

CREATE INDEX fki_interests_per_profile_profile_id_fkey ON public.interests_per_profile USING btree (profile_id);


--
-- Name: role_changes cambiosderoles_rol_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.role_changes
    ADD CONSTRAINT cambiosderoles_rol_id_fkey FOREIGN KEY (role_id) REFERENCES public.roles(id) ON DELETE CASCADE;


--
-- Name: interests category_id_foreign_key; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.interests
    ADD CONSTRAINT category_id_foreign_key FOREIGN KEY (category_id) REFERENCES public.categories(id) ON DELETE CASCADE;


--
-- Name: interests_per_profile interests_per_profile_category_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.interests_per_profile
    ADD CONSTRAINT interests_per_profile_category_id_fkey FOREIGN KEY (category_interest_id) REFERENCES public.categories(id) ON DELETE CASCADE;


--
-- Name: interests_per_profile interests_per_profile_interest_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.interests_per_profile
    ADD CONSTRAINT interests_per_profile_interest_id_fkey FOREIGN KEY (interest_id) REFERENCES public.interests(id);


--
-- Name: interests_per_profile interests_per_profile_profile_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.interests_per_profile
    ADD CONSTRAINT interests_per_profile_profile_id_fkey FOREIGN KEY (profile_id) REFERENCES public.profiles(id) ON DELETE CASCADE;


--
-- Name: profiles profiles_user_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.profiles
    ADD CONSTRAINT profiles_user_id_fkey FOREIGN KEY (user_uid) REFERENCES public.users(uid) ON DELETE CASCADE;


--
-- Name: role_changes role_changes_user_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: admin
--

ALTER TABLE ONLY public.role_changes
    ADD CONSTRAINT role_changes_user_id_fkey FOREIGN KEY (user_uid) REFERENCES public.users(uid) ON DELETE CASCADE;


--
-- PostgreSQL database dump complete
--

