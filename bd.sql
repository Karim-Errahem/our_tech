-- WARNING: This schema is for context only and is not meant to be run.
-- Table order and constraints may not be valid for execution.

CREATE TABLE public.admins (
  id integer GENERATED ALWAYS AS IDENTITY NOT NULL,
  name character varying NOT NULL,
  password character varying NOT NULL,
  CONSTRAINT admins_pkey PRIMARY KEY (id)
);
CREATE TABLE public.cart (
  id bigint GENERATED ALWAYS AS IDENTITY NOT NULL,
  user_id bigint NOT NULL,
  pid bigint NOT NULL,
  name character varying NOT NULL,
  price double precision NOT NULL,
  quantity integer NOT NULL,
  image text NOT NULL,
  product_id bigint,
  CONSTRAINT cart_pkey PRIMARY KEY (id),
  CONSTRAINT cart_user_id_fkey FOREIGN KEY (user_id) REFERENCES public.users(id),
  CONSTRAINT cart_pid_fkey FOREIGN KEY (pid) REFERENCES public.products(id)
);
CREATE TABLE public.messages (
  id bigint GENERATED ALWAYS AS IDENTITY NOT NULL,
  user_id bigint NOT NULL,
  name character varying NOT NULL,
  email character varying NOT NULL,
  number character varying NOT NULL,
  message character varying NOT NULL,
  created_at timestamp without time zone,
  CONSTRAINT messages_pkey PRIMARY KEY (id),
  CONSTRAINT messages_user_id_fkey FOREIGN KEY (user_id) REFERENCES public.users(id)
);
CREATE TABLE public.orders (
  id bigint GENERATED ALWAYS AS IDENTITY NOT NULL,
  user_id bigint NOT NULL,
  name character varying NOT NULL,
  number character varying NOT NULL,
  email character varying NOT NULL,
  method character varying NOT NULL,
  address character varying NOT NULL,
  total_products character varying NOT NULL,
  total_price double precision NOT NULL,
  placed_on date NOT NULL DEFAULT CURRENT_DATE,
  payment_status character varying NOT NULL DEFAULT 'pending'::character varying,
  placed_at timestamp without time zone,
  CONSTRAINT orders_pkey PRIMARY KEY (id),
  CONSTRAINT orders_user_id_fkey FOREIGN KEY (user_id) REFERENCES public.users(id)
);
CREATE TABLE public.products (
  id bigint GENERATED ALWAYS AS IDENTITY NOT NULL,
  name character varying NOT NULL,
  details text NOT NULL,
  price double precision NOT NULL,
  image_01 text NOT NULL,
  image_02 text NOT NULL,
  image_03 text NOT NULL,
  image text,
  image_text character varying,
  CONSTRAINT products_pkey PRIMARY KEY (id)
);
CREATE TABLE public.users (
  id bigint GENERATED ALWAYS AS IDENTITY NOT NULL,
  name character varying NOT NULL,
  email character varying NOT NULL,
  password character varying NOT NULL,
  CONSTRAINT users_pkey PRIMARY KEY (id)
);
CREATE TABLE public.wishlist (
  id bigint GENERATED ALWAYS AS IDENTITY NOT NULL,
  user_id bigint NOT NULL,
  pid bigint NOT NULL,
  name character varying NOT NULL,
  price double precision NOT NULL,
  image text NOT NULL,
  product_id bigint,
  CONSTRAINT wishlist_pkey PRIMARY KEY (id),
  CONSTRAINT wishlist_user_id_fkey FOREIGN KEY (user_id) REFERENCES public.users(id),
  CONSTRAINT wishlist_pid_fkey FOREIGN KEY (pid) REFERENCES public.products(id)
);